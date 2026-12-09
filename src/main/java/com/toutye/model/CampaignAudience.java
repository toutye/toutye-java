package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Who a campaign goes to.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class CampaignAudience {
    @JsonProperty("groupIds")
    private List<String> groupIds;
    @JsonProperty("contactIds")
    private List<String> contactIds;
    @JsonProperty("importId")
    private String importId;

    private CampaignAudience() {
    }

    /**
     * The groupIds.
     *
     * @return the groupIds
     */
    public List<String> getGroupIds() {
        return groupIds == null ? Collections.emptyList() : Collections.unmodifiableList(groupIds);
    }

    /**
     * The contactIds.
     *
     * @return the contactIds
     */
    public List<String> getContactIds() {
        return contactIds == null ? Collections.emptyList() : Collections.unmodifiableList(contactIds);
    }

    /**
     * The importId.
     *
     * @return the importId
     */
    public String getImportId() {
        return importId;
    }

    @Override
    public String toString() {
        return "CampaignAudience{" + "groupIds=" + groupIds + ", " + "contactIds=" + contactIds + ", " + "importId=" + importId + "}";
    }
}
