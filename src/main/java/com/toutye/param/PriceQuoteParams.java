package com.toutye.param;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * What pricing.quote prices.
 */
public final class PriceQuoteParams {
    private final String to;
    private final String category;
    private final Boolean inServiceWindow;
    private final String numberId;

    private PriceQuoteParams(Builder b) {
        this.to = b.to;
        this.category = b.category;
        this.inServiceWindow = b.inServiceWindow;
        this.numberId = b.numberId;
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
     * A builder holding these values, to make a changed copy.
     *
     * @return the builder
     */
    public Builder toBuilder() {
        return new Builder()
            .to(to)
            .category(category)
            .inServiceWindow(inServiceWindow)
            .numberId(numberId);
    }

    /**
     * The recipient's phone in international form.
     *
     * @return the to, or null when unset
     */
    public String getTo() {
        return to;
    }

    /**
     * marketing, utility, authentication or service.
     *
     * @return the category, or null when unset
     */
    public String getCategory() {
        return category;
    }

    /**
     * Whether the person wrote in the last 24 hours.
     *
     * @return the inServiceWindow, or null when unset
     */
    public Boolean getInServiceWindow() {
        return inServiceWindow;
    }

    /**
     * The number that would send.
     *
     * @return the numberId, or null when unset
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The query parameters these filters send; unset ones are left out.
     *
     * @return an ordered map of names to values
     */
    public Map<String, String> toQueryParams() {
        Map<String, String> q = new LinkedHashMap<>();
        if (to != null) {
            q.put("to", String.valueOf(to));
        }
        if (category != null) {
            q.put("category", String.valueOf(category));
        }
        if (inServiceWindow != null) {
            q.put("inServiceWindow", String.valueOf(inServiceWindow));
        }
        if (numberId != null) {
            q.put("numberId", String.valueOf(numberId));
        }
        return q;
    }

    @Override
    public String toString() {
        return "PriceQuoteParams{" + "to=" + to + ", " + "category=" + category + ", " + "inServiceWindow=" + inServiceWindow + ", " + "numberId=" + numberId + "}";
    }

    /**
     * Builds {@link PriceQuoteParams}.
     */
    public static final class Builder {
        private String to;
        private String category;
        private Boolean inServiceWindow;
        private String numberId;

        private Builder() {
        }

        /**
         * The recipient's phone in international form.
         *
         * @param to the value, or null to unset
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * marketing, utility, authentication or service.
         *
         * @param category the value, or null to unset
         * @return this builder
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * Whether the person wrote in the last 24 hours.
         *
         * @param inServiceWindow the value, or null to unset
         * @return this builder
         */
        public Builder inServiceWindow(Boolean inServiceWindow) {
            this.inServiceWindow = inServiceWindow;
            return this;
        }

        /**
         * The number that would send.
         *
         * @param numberId the value, or null to unset
         * @return this builder
         */
        public Builder numberId(String numberId) {
            this.numberId = numberId;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public PriceQuoteParams build() {
            return new PriceQuoteParams(this);
        }
    }
}
