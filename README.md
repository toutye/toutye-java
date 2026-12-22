# Toutye Java

The official Java library for the [Toutye](https://toutye.com) API: send and receive WhatsApp messages, manage contacts, templates and campaigns, and check webhook deliveries.

Java 11 or newer. Dependencies: Jackson only.

## Install

The library is not on Maven Central yet. Build it from its source, which puts it in your local Maven repository:

```sh
git clone https://github.com/toutye/toutye-java
cd toutye-java
mvn install -DskipTests
```

Then, with Maven:

```xml
<dependency>
  <groupId>com.toutye</groupId>
  <artifactId>toutye-java</artifactId>
  <version>1.1.0</version>
</dependency>
```

Or Gradle, with `mavenLocal()` in its `repositories`:

```groovy
implementation "com.toutye:toutye-java:1.1.0"
```

## Send a text

```java
import com.toutye.Toutye;
import com.toutye.model.Message;
import com.toutye.param.MessageSendParams;
import com.toutye.param.TextContent;

Toutye client = Toutye.builder().apiKey("tt_live_...").build(); // or Toutye.fromEnv(): reads TOUTYE_API_KEY

Message m = client.messages().send(MessageSendParams.builder()
    .to("+2250700000000")
    .type("text")
    .text(TextContent.of("Your order is on its way."))
    .build());
System.out.println(m.getId() + " " + m.getStatus());
```

`from` (a number id from `client.numbers().list()`) can be left out when the account has one number.

## Send a template

Outside the 24-hour service window, WhatsApp allows only approved templates.

```java
client.messages().send(MessageSendParams.builder()
    .to("+2250700000000")
    .type("template")
    .template(TemplateContent.builder().name("order_shipped").language("fr").parameters("A-1042").build())
    .build());
```

## Iterate a list

Lists are newest first. `list` returns one page; `listAutoPaging` fetches the next pages as you iterate.

```java
for (Message m : client.messages().listAutoPaging(MessageListParams.builder().status("failed").build())) {
    System.out.println(m.getId());
}

client.contacts().listAutoPaging().stream().limit(100).forEach(c -> System.out.println(c.getPhone()));
```

Numbers and webhook endpoints are not paged: their `listAutoPaging` makes one call. A conversation from `conversations().get` holds its latest messages; when `hasMore()` is true, ask for the older ones with `messages().list` and `conversationId`, `before` and `beforeId`, from the first message you have.

## Verify a webhook

Pass the raw request body, exactly as received, the headers and the endpoint's signing secret.

```java
import com.toutye.SignatureException;
import com.toutye.Webhook;
import com.toutye.event.EndpointVerificationEvent;
import com.toutye.event.MessageDeliveredEvent;
import com.toutye.event.WebhookEvent;

try {
    WebhookEvent event = Webhook.verify(rawBody, headers, secret);
    if (event instanceof EndpointVerificationEvent) {
        String challenge = ((EndpointVerificationEvent) event).getData().getChallenge();
        // answer 200 with the challenge as the body
    } else if (event instanceof MessageDeliveredEvent) {
        String id = ((MessageDeliveredEvent) event).getData().getMessageId();
    }
} catch (SignatureException e) {
    // answer 400
}
```

When you add the address or press Verify, Toutye posts `endpoint.verification`: answer 200 with its `challenge`, as above, or the address stays unverified and gets no events.

Each event type has its own class in `com.toutye.event`; a type this library does not know arrives as `UnknownEvent`. A delivery tried again keeps its `id`: skip ids you have seen. On `ContactErasedEvent`, erase your own copy of that person too. `Webhook.verify(body, timestampHeader, signatureHeader, secret)` takes the two header values directly, and `WebhookOptions` sets the tolerance (default five minutes).

## Errors

Every failure is a `ToutyeException` with `getStatus()`, `getCode()`, `getMessage()`, `getField()` and `getRequestId()`.

| Class | When |
| --- | --- |
| `ValidationException` | 400, 422 |
| `AuthenticationException` | 401 |
| `PermissionException` | 403 |
| `NotFoundException` | 404 |
| `ConflictException` | 409 |
| `RateLimitException` | 429, with `getRetryAfter()` |
| `ServerException` | 5xx |
| `ConnectionException` | no answer or timeout (status 0) |
| `SignatureException` | a webhook signature check failed |

Any other status (402, 413, ...) is a plain `ToutyeException`.

```java
try {
    client.messages().get("msg_123");
} catch (NotFoundException e) {
    System.out.println(e.getCode() + ": " + e.getMessage());
}
```

## Options

```java
Toutye client = Toutye.builder()
    .apiKey("tt_test_...")
    .timeout(Duration.ofSeconds(10))            // per attempt, default 30 s
    .maxRetries(3)                              // default 2
    .build();
```

Retries cover 429, 5xx and connection failures, for GET, DELETE, `messages().send` and `messages().sendBatch`. Other POSTs and PATCH are never retried. A send always carries an Idempotency-Key (your `RequestOptions.idempotencyKey("...")`, else the message's `idempotencyKey`, else a new one), so a retry never sends twice. A batch's key covers each message by its place in the list; a message may also carry its own. A `Retry-After` answer is honoured, up to 60 seconds.

Supply your own `HttpTransport` with `httpTransport(...)` to use a proxy or a test double.

## Examples

`examples/send` sends a text and follows it until delivered; `examples/check` reads the account, numbers, messages and a price. They are not part of the published library.

```sh
mvn -q package -DskipTests
mvn -q dependency:build-classpath -Dmdep.includeScope=runtime -Dmdep.outputFile=target/classpath.txt
export TOUTYE_API_KEY=... TOUTYE_TO=+2250700000000
java -cp "target/toutye-java-1.1.0.jar:$(cat target/classpath.txt)" examples/send/Send.java
java -cp "target/toutye-java-1.1.0.jar:$(cat target/classpath.txt)" examples/check/Check.java
```

## Licence

MIT.
