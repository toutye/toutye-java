package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a TemplateStatusChanged.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class TemplateStatusChangedData {
    @JsonProperty("templateId")
    private String templateId;
    @JsonProperty("name")
    private String name;
    @JsonProperty("language")
    private String language;
    @JsonProperty("status")
    private String status;
    @JsonProperty("previousStatus")
    private String previousStatus;
    @JsonProperty("category")
    private String category;
    @JsonProperty("quality")
    private String quality;
    @JsonProperty("reason")
    private String reason;

    private TemplateStatusChangedData() {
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
     * The name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * The language.
     *
     * @return the language
     */
    public String getLanguage() {
        return language;
    }

    /**
     * The status.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * The previousStatus.
     *
     * @return the previousStatus
     */
    public String getPreviousStatus() {
        return previousStatus;
    }

    /**
     * The category.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * The quality.
     *
     * @return the quality
     */
    public String getQuality() {
        return quality;
    }

    /**
     * The reason.
     *
     * @return the reason
     */
    public String getReason() {
        return reason;
    }

    @Override
    public String toString() {
        return "TemplateStatusChangedData{" + "templateId=" + templateId + ", " + "name=" + name + ", " + "language=" + language + ", " + "status=" + status + ", " + "previousStatus=" + previousStatus + ", " + "category=" + category + ", " + "quality=" + quality + ", " + "reason=" + reason + "}";
    }
}
