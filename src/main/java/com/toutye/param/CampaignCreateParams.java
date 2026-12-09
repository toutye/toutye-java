package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * What campaigns.create creates.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class CampaignCreateParams {
    @JsonProperty("name")
    private final String name;
    @JsonProperty("numberId")
    private final String numberId;
    @JsonProperty("templateId")
    private final String templateId;
    @JsonProperty("variables")
    private final Map<String, String> variables;
    @JsonProperty("audience")
    private final CampaignAudienceParams audience;
    @JsonProperty("scheduledAt")
    private final Instant scheduledAt;
    @JsonProperty("ratePerMinute")
    private final Integer ratePerMinute;

    private CampaignCreateParams(Builder b) {
        this.name = b.name;
        this.numberId = b.numberId;
        this.templateId = b.templateId;
        this.variables = b.variables == null ? null : Collections.unmodifiableMap(new LinkedHashMap<>(b.variables));
        this.audience = b.audience;
        this.scheduledAt = b.scheduledAt;
        this.ratePerMinute = b.ratePerMinute;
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
            .name(name)
            .numberId(numberId)
            .templateId(templateId)
            .variables(variables)
            .audience(audience)
            .scheduledAt(scheduledAt)
            .ratePerMinute(ratePerMinute);
    }

    /**
     * A name for you and your team.
     *
     * @return the name, or null when unset
     */
    public String getName() {
        return name;
    }

    /**
     * The number that sends.
     *
     * @return the numberId, or null when unset
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The template sent.
     *
     * @return the templateId, or null when unset
     */
    public String getTemplateId() {
        return templateId;
    }

    /**
     * The template's variables.
     *
     * @return the variables, or null when unset
     */
    public Map<String, String> getVariables() {
        return variables;
    }

    /**
     * Who it goes to.
     *
     * @return the audience, or null when unset
     */
    public CampaignAudienceParams getAudience() {
        return audience;
    }

    /**
     * When it starts; unset keeps it a draft until launched.
     *
     * @return the scheduledAt, or null when unset
     */
    public Instant getScheduledAt() {
        return scheduledAt;
    }

    /**
     * Messages a minute.
     *
     * @return the ratePerMinute, or null when unset
     */
    public Integer getRatePerMinute() {
        return ratePerMinute;
    }

    @Override
    public String toString() {
        return "CampaignCreateParams{" + "name=" + name + ", " + "numberId=" + numberId + ", " + "templateId=" + templateId + ", " + "variables=" + variables + ", " + "audience=" + audience + ", " + "scheduledAt=" + scheduledAt + ", " + "ratePerMinute=" + ratePerMinute + "}";
    }

    /**
     * Builds {@link CampaignCreateParams}.
     */
    public static final class Builder {
        private String name;
        private String numberId;
        private String templateId;
        private Map<String, String> variables;
        private CampaignAudienceParams audience;
        private Instant scheduledAt;
        private Integer ratePerMinute;

        private Builder() {
        }

        /**
         * A name for you and your team.
         *
         * @param name the value, or null to unset
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The number that sends.
         *
         * @param numberId the value, or null to unset
         * @return this builder
         */
        public Builder numberId(String numberId) {
            this.numberId = numberId;
            return this;
        }

        /**
         * The template sent.
         *
         * @param templateId the value, or null to unset
         * @return this builder
         */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /**
         * The template's variables.
         *
         * @param variables the value, or null to unset
         * @return this builder
         */
        public Builder variables(Map<String, String> variables) {
            this.variables = variables;
            return this;
        }

        /**
         * Who it goes to.
         *
         * @param audience the value, or null to unset
         * @return this builder
         */
        public Builder audience(CampaignAudienceParams audience) {
            this.audience = audience;
            return this;
        }

        /**
         * When it starts; unset keeps it a draft until launched.
         *
         * @param scheduledAt the value, or null to unset
         * @return this builder
         */
        public Builder scheduledAt(Instant scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }

        /**
         * Messages a minute.
         *
         * @param ratePerMinute the value, or null to unset
         * @return this builder
         */
        public Builder ratePerMinute(Integer ratePerMinute) {
            this.ratePerMinute = ratePerMinute;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public CampaignCreateParams build() {
            return new CampaignCreateParams(this);
        }
    }
}
