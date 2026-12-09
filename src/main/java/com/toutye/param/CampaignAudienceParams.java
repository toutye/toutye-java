package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Who a new campaign goes to.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class CampaignAudienceParams {
    @JsonProperty("groupIds")
    private final List<String> groupIds;
    @JsonProperty("contactIds")
    private final List<String> contactIds;

    private CampaignAudienceParams(Builder b) {
        this.groupIds = b.groupIds == null ? null : Collections.unmodifiableList(new ArrayList<>(b.groupIds));
        this.contactIds = b.contactIds == null ? null : Collections.unmodifiableList(new ArrayList<>(b.contactIds));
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
            .groupIds(groupIds)
            .contactIds(contactIds);
    }

    /**
     * Contact groups.
     *
     * @return the groupIds, or null when unset
     */
    public List<String> getGroupIds() {
        return groupIds;
    }

    /**
     * Single contacts.
     *
     * @return the contactIds, or null when unset
     */
    public List<String> getContactIds() {
        return contactIds;
    }

    @Override
    public String toString() {
        return "CampaignAudienceParams{" + "groupIds=" + groupIds + ", " + "contactIds=" + contactIds + "}";
    }

    /**
     * Builds {@link CampaignAudienceParams}.
     */
    public static final class Builder {
        private List<String> groupIds;
        private List<String> contactIds;

        private Builder() {
        }

        /**
         * Contact groups.
         *
         * @param groupIds the value, or null to unset
         * @return this builder
         */
        public Builder groupIds(List<String> groupIds) {
            this.groupIds = groupIds;
            return this;
        }

        /**
         * Contact groups.
         *
         * @param groupIds the values
         * @return this builder
         */
        public Builder groupIds(String... groupIds) {
            this.groupIds = groupIds == null ? null : Arrays.asList(groupIds);
            return this;
        }

        /**
         * Single contacts.
         *
         * @param contactIds the value, or null to unset
         * @return this builder
         */
        public Builder contactIds(List<String> contactIds) {
            this.contactIds = contactIds;
            return this;
        }

        /**
         * Single contacts.
         *
         * @param contactIds the values
         * @return this builder
         */
        public Builder contactIds(String... contactIds) {
            this.contactIds = contactIds == null ? null : Arrays.asList(contactIds);
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public CampaignAudienceParams build() {
            return new CampaignAudienceParams(this);
        }
    }
}
