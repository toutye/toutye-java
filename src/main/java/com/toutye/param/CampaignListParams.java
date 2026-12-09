package com.toutye.param;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Filters for campaigns.list.
 */
public final class CampaignListParams {
    private final String status;

    private CampaignListParams(Builder b) {
        this.status = b.status;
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
            .status(status);
    }

    /**
     * Only campaigns with this status.
     *
     * @return the status, or null when unset
     */
    public String getStatus() {
        return status;
    }

    /**
     * The query parameters these filters send; unset ones are left out.
     *
     * @return an ordered map of names to values
     */
    public Map<String, String> toQueryParams() {
        Map<String, String> q = new LinkedHashMap<>();
        if (status != null) {
            q.put("status", String.valueOf(status));
        }
        return q;
    }

    @Override
    public String toString() {
        return "CampaignListParams{" + "status=" + status + "}";
    }

    /**
     * Builds {@link CampaignListParams}.
     */
    public static final class Builder {
        private String status;

        private Builder() {
        }

        /**
         * Only campaigns with this status.
         *
         * @param status the value, or null to unset
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public CampaignListParams build() {
            return new CampaignListParams(this);
        }
    }
}
