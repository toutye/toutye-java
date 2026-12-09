import com.toutye.Toutye;
import com.toutye.ToutyeException;
import com.toutye.model.Message;
import com.toutye.param.MessageSendParams;
import com.toutye.param.TemplateContent;
import com.toutye.param.TextContent;
import java.time.Duration;
import java.time.Instant;

/**
 * Sends one message and follows it until it is delivered, read or failed.
 *
 * Environment: TOUTYE_API_KEY, TOUTYE_TO, optional TOUTYE_BASE_URL and TOUTYE_TEXT.
 * Set TOUTYE_TEMPLATE (a template name) and TOUTYE_TEMPLATE_LANGUAGE to send a template instead.
 */
public class Send {
    public static void main(String[] args) throws InterruptedException {
        String to = required("TOUTYE_TO");
        Toutye.Builder b = Toutye.builder();
        String baseUrl = System.getenv("TOUTYE_BASE_URL");
        if (baseUrl != null && !baseUrl.isEmpty()) {
            b.baseUrl(baseUrl);
        }
        Toutye client = b.build();

        String template = System.getenv("TOUTYE_TEMPLATE");
        MessageSendParams.Builder params = MessageSendParams.builder().to(to);
        if (template != null && !template.isEmpty()) {
            String language = System.getenv().getOrDefault("TOUTYE_TEMPLATE_LANGUAGE", "en");
            params.type("template").template(TemplateContent.builder().name(template).language(language).build());
        } else {
            String text = System.getenv().getOrDefault("TOUTYE_TEXT", "Hello from toutye-java " + Toutye.VERSION);
            params.type("text").text(TextContent.of(text));
        }

        Message m;
        try {
            m = client.messages().send(params.build());
        } catch (ToutyeException e) {
            System.out.println("refused: " + e.getClass().getSimpleName() + " " + e.getStatus() + " " + e.getCode() + ": " + e.getMessage());
            System.exit(1);
            return;
        }
        System.out.println("sent " + m.getId() + " status " + m.getStatus());

        Instant deadline = Instant.now().plus(Duration.ofSeconds(120));
        String status = m.getStatus();
        while (!isFinal(status) && Instant.now().isBefore(deadline)) {
            Thread.sleep(3000);
            m = client.messages().get(m.getId());
            if (!m.getStatus().equals(status)) {
                System.out.println("status " + m.getStatus());
            }
            status = m.getStatus();
        }
        System.out.println("final " + m.getId() + " " + status + (m.getError() != null ? " (" + m.getError().getCode() + ": " + m.getError().getMessage() + ")" : ""));
        System.exit("delivered".equals(status) || "read".equals(status) ? 0 : 1);
    }

    private static boolean isFinal(String status) {
        return "delivered".equals(status) || "read".equals(status) || "failed".equals(status);
    }

    private static String required(String name) {
        String v = System.getenv(name);
        if (v == null || v.isEmpty()) {
            System.err.println("Set " + name + ".");
            System.exit(2);
        }
        return v;
    }
}
