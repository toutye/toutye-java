package com.toutye;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.DoubleSupplier;
import java.util.function.Function;

/**
 * The Toutye API client. Create one and share it; it is safe to use from many threads.
 *
 * <pre>{@code
 * Toutye client = Toutye.builder().apiKey("tk_live_...").build();
 * Message m = client.messages().send(MessageSendParams.builder()
 *     .to("+2250700000000").type("text").text(TextContent.of("Hello")).build());
 * }</pre>
 */
public final class Toutye {
    /** This library's version. */
    public static final String VERSION = "1.0.0";
    /** The production API address. */
    public static final String DEFAULT_BASE_URL = "https://api.toutye.com";
    /** The default time allowed for each attempt. */
    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);
    /** The default number of retries after the first attempt. */
    public static final int DEFAULT_MAX_RETRIES = 2;
    /** The environment variable read when no API key is given. */
    public static final String API_KEY_ENV = "TOUTYE_API_KEY";

    private final Requester requester;
    private final MessagesService messages;
    private final ContactsService contacts;
    private final ConversationsService conversations;
    private final TemplatesService templates;
    private final CampaignsService campaigns;
    private final FilesService files;
    private final AccountService account;
    private final NumbersService numbers;
    private final WalletService wallet;
    private final PricingService pricing;
    private final WebhookEndpointsService webhookEndpoints;
    private final EventsService events;

    /**
     * A client with the API key from the TOUTYE_API_KEY environment variable and the defaults.
     *
     * @throws IllegalStateException when TOUTYE_API_KEY is not set
     */
    public Toutye() {
        this(builder());
    }

    /**
     * A client with this API key and the defaults.
     *
     * @param apiKey the API key
     */
    public Toutye(String apiKey) {
        this(builder().apiKey(apiKey));
    }

    private Toutye(Builder b) {
        String key = blankToNull(b.apiKey);
        if (key == null) {
            key = blankToNull(b.env.apply(API_KEY_ENV));
        }
        if (key == null) {
            throw new IllegalStateException("No API key: pass one with apiKey(...) or set " + API_KEY_ENV + ".");
        }
        String url = b.baseUrl == null ? DEFAULT_BASE_URL : b.baseUrl.trim();
        while (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }
        HttpTransport transport = b.transport != null ? b.transport : new JdkHttpTransport(b.timeout);
        this.requester = new Requester(key, url, b.timeout, b.maxRetries, transport, b.sleeper, b.random);
        this.messages = new MessagesService(requester);
        this.contacts = new ContactsService(requester);
        this.conversations = new ConversationsService(requester);
        this.templates = new TemplatesService(requester);
        this.campaigns = new CampaignsService(requester);
        this.files = new FilesService(requester);
        this.account = new AccountService(requester);
        this.numbers = new NumbersService(requester);
        this.wallet = new WalletService(requester);
        this.pricing = new PricingService(requester);
        this.webhookEndpoints = new WebhookEndpointsService(requester);
        this.events = new EventsService(requester);
    }

    /**
     * A client from the environment: TOUTYE_API_KEY, and the defaults.
     *
     * @return the client
     * @throws IllegalStateException when TOUTYE_API_KEY is not set
     */
    public static Toutye fromEnv() {
        return new Toutye();
    }

    /**
     * A builder for a client with other options.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    private static String blankToNull(String s) {
        return s == null || s.trim().isEmpty() ? null : s.trim();
    }

    /**
     * The API address this client calls, without a trailing slash.
     *
     * @return the address
     */
    public String getBaseUrl() {
        return requester.baseUrl();
    }

    /**
     * The time allowed for each attempt.
     *
     * @return the timeout
     */
    public Duration getTimeout() {
        return requester.timeout();
    }

    /**
     * How many times a failed request may be retried.
     *
     * @return the retries
     */
    public int getMaxRetries() {
        return requester.maxRetries();
    }

    /**
     * Messages: send, list, get, cancel, erase.
     *
     * @return the messages API
     */
    public MessagesService messages() {
        return messages;
    }

    /**
     * Contacts.
     *
     * @return the contacts API
     */
    public ContactsService contacts() {
        return contacts;
    }

    /**
     * Conversations.
     *
     * @return the conversations API
     */
    public ConversationsService conversations() {
        return conversations;
    }

    /**
     * Message templates.
     *
     * @return the templates API
     */
    public TemplatesService templates() {
        return templates;
    }

    /**
     * Campaigns.
     *
     * @return the campaigns API
     */
    public CampaignsService campaigns() {
        return campaigns;
    }

    /**
     * File uploads.
     *
     * @return the files API
     */
    public FilesService files() {
        return files;
    }

    /**
     * Your account.
     *
     * @return the account API
     */
    public AccountService account() {
        return account;
    }

    /**
     * Your WhatsApp numbers.
     *
     * @return the numbers API
     */
    public NumbersService numbers() {
        return numbers;
    }

    /**
     * Your wallet.
     *
     * @return the wallet API
     */
    public WalletService wallet() {
        return wallet;
    }

    /**
     * Prices.
     *
     * @return the pricing API
     */
    public PricingService pricing() {
        return pricing;
    }

    /**
     * Webhook endpoints.
     *
     * @return the webhook endpoints API
     */
    public WebhookEndpointsService webhookEndpoints() {
        return webhookEndpoints;
    }

    /**
     * Events.
     *
     * @return the events API
     */
    public EventsService events() {
        return events;
    }

    /**
     * Builds a {@link Toutye} client.
     */
    public static final class Builder {
        private String apiKey;
        private String baseUrl;
        private Duration timeout = DEFAULT_TIMEOUT;
        private int maxRetries = DEFAULT_MAX_RETRIES;
        private HttpTransport transport;
        private Sleeper sleeper = Sleeper.DEFAULT;
        private DoubleSupplier random = () -> ThreadLocalRandom.current().nextDouble();
        private Function<String, String> env = System::getenv;

        private Builder() {
        }

        /**
         * The API key. When unset, TOUTYE_API_KEY is read.
         *
         * @param apiKey the key
         * @return this builder
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        /**
         * The API address; default https://api.toutye.com. Staging is https://api.staging.toutye.com.
         *
         * @param baseUrl the address
         * @return this builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /**
         * The time allowed for each attempt; default 30 seconds.
         *
         * @param timeout a positive duration
         * @return this builder
         */
        public Builder timeout(Duration timeout) {
            Objects.requireNonNull(timeout, "timeout");
            if (timeout.isZero() || timeout.isNegative()) {
                throw new IllegalArgumentException("timeout must be positive");
            }
            this.timeout = timeout;
            return this;
        }

        /**
         * How many times a failed request may be retried; default 2 (so up to 3 attempts).
         *
         * @param maxRetries zero or more
         * @return this builder
         */
        public Builder maxRetries(int maxRetries) {
            if (maxRetries < 0) {
                throw new IllegalArgumentException("maxRetries must not be negative");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * The HTTP layer; default java.net.http.HttpClient.
         *
         * @param transport the transport
         * @return this builder
         */
        public Builder httpTransport(HttpTransport transport) {
            this.transport = Objects.requireNonNull(transport, "transport");
            return this;
        }

        Builder sleeper(Sleeper sleeper) {
            this.sleeper = sleeper;
            return this;
        }

        Builder random(DoubleSupplier random) {
            this.random = random;
            return this;
        }

        Builder env(Function<String, String> env) {
            this.env = env;
            return this;
        }

        /**
         * Builds the client.
         *
         * @return the client
         * @throws IllegalStateException when no API key is given and TOUTYE_API_KEY is not set
         */
        public Toutye build() {
            return new Toutye(this);
        }
    }
}
