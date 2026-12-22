package com.toutye;

/**
 * Options for one request.
 */
public final class RequestOptions {
    private final String idempotencyKey;

    private RequestOptions(Builder b) {
        this.idempotencyKey = b.idempotencyKey;
    }

    /**
     * A new builder.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Options carrying only an idempotency key.
     *
     * @param key the key
     * @return the options
     */
    public static RequestOptions idempotencyKey(String key) {
        return builder().idempotencyKey(key).build();
    }

    /**
     * The Idempotency-Key of messages.send and messages.sendBatch: the same key sends once. The API
     * reads it on no other call.
     *
     * @return the key, or null
     */
    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    /**
     * Builds {@link RequestOptions}.
     */
    public static final class Builder {
        private String idempotencyKey;

        private Builder() {
        }

        /**
         * Sets the Idempotency-Key header.
         *
         * @param idempotencyKey the key, or null
         * @return this builder
         */
        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the options
         */
        public RequestOptions build() {
            return new RequestOptions(this);
        }
    }
}
