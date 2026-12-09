package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.Map;

/**
 * One version of a campaign's message (A/B testing).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class CampaignVersion {
    @JsonProperty("key")
    private String key;
    @JsonProperty("templateId")
    private String templateId;
    @JsonProperty("variables")
    private Map<String, String> variables;
    @JsonProperty("share")
    private double share;

    private CampaignVersion() {
    }

    /**
     * A, B, ...
     *
     * @return the key
     */
    public String getKey() {
        return key;
    }

    /**
     * The templateId.
     *
     * @return the templateId
     */
    public String getTemplateId() {
        return templateId;
    }

    /**
     * The blanks and what fills them, like { "body.1": "contact:name" }.
     *
     * @return the variables
     */
    public Map<String, String> getVariables() {
        return variables == null ? Collections.emptyMap() : Collections.unmodifiableMap(variables);
    }

    /**
     * Percent of the audience that gets this version.
     *
     * @return the share
     */
    public double getShare() {
        return share;
    }

    @Override
    public String toString() {
        return "CampaignVersion{" + "key=" + key + ", " + "templateId=" + templateId + ", " + "variables=" + variables + ", " + "share=" + share + "}";
    }
}
