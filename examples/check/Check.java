import com.toutye.Toutye;
import com.toutye.ToutyeException;
import com.toutye.model.Account;
import com.toutye.model.Message;
import com.toutye.model.PhoneNumber;
import com.toutye.model.PriceQuote;
import com.toutye.param.MessageListParams;
import com.toutye.param.PriceQuoteParams;

/**
 * Reads the account, its numbers, the newest messages and a price, then shows a not-found error.
 *
 * Environment: TOUTYE_API_KEY, TOUTYE_TO, optional TOUTYE_BASE_URL.
 */
public class Check {
    public static void main(String[] args) {
        Toutye.Builder b = Toutye.builder();
        String baseUrl = System.getenv("TOUTYE_BASE_URL");
        if (baseUrl != null && !baseUrl.isEmpty()) {
            b.baseUrl(baseUrl);
        }
        Toutye client = b.build();

        Account a = client.account().get();
        System.out.println("account " + a.getId() + " " + a.getName() + " (" + a.getKeyMode() + ", " + a.getCurrency() + ")");

        for (PhoneNumber n : client.numbers().list().getData()) {
            System.out.println("number " + n.getId() + " " + n.getPhone() + " " + n.getStatus());
        }

        client.messages().listAutoPaging(MessageListParams.builder().limit(2).build()).stream().limit(5).forEach((Message m) ->
            System.out.println("message " + m.getId() + " " + m.getDirection() + " " + m.getStatus() + " " + m.getCreatedAt()));

        String to = System.getenv("TOUTYE_TO");
        if (to != null && !to.isEmpty()) {
            PriceQuote q = client.pricing().quote(PriceQuoteParams.builder().to(to).category("service").build());
            System.out.println("quote " + q.getCategory() + " " + q.getPriceMicros() + " micros " + q.getCurrency() + (q.isFree() ? " (free)" : ""));
        }

        try {
            client.messages().get("msg_does_not_exist");
            System.out.println("unexpected: the message exists");
            System.exit(1);
        } catch (ToutyeException e) {
            System.out.println("error " + e.getClass().getSimpleName() + " " + e.getStatus() + " " + e.getCode() + ": " + e.getMessage());
        }
    }
}
