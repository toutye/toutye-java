package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * A message template approved (or waiting) at Meta.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Template {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("language")
    private String language;
    @JsonProperty("category")
    private String category;
    @JsonProperty("components")
    private List<Map<String, Object>> components;
    @JsonProperty("status")
    private String status;
    @JsonProperty("rejectedReason")
    private String rejectedReason;
    @JsonProperty("quality")
    private String quality;
    @JsonProperty("createdAt")
    private Instant createdAt;
    @JsonProperty("updatedAt")
    private Instant updatedAt;

    private Template() {
    }

    /**
     * The id.
     *
     * @return the id
     */
    public String getId() {
        return id;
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
     * Language code, like en or fr.
     *
     * @return the language
     */
    public String getLanguage() {
        return language;
    }

    /**
     * marketing, utility or authentication.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Header, body, footer and buttons, in WhatsApp Cloud API form.
     *
     * @return the components
     */
    public List<Map<String, Object>> getComponents() {
        return components == null ? Collections.emptyList() : Collections.unmodifiableList(components);
    }

    /**
     * draft, staff_review, staff_rejected, submitted, approved, rejected, paused or disabled.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Why it was refused.
     *
     * @return the rejectedReason
     */
    public String getRejectedReason() {
        return rejectedReason;
    }

    /**
     * Meta's quality: GREEN, YELLOW, RED or UNKNOWN.
     *
     * @return the quality
     */
    public String getQuality() {
        return quality;
    }

    /**
     * When it was created.
     *
     * @return the createdAt
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    /**
     * When it last changed.
     *
     * @return the updatedAt
     */
    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "Template{" + "id=" + id + ", " + "name=" + name + ", " + "language=" + language + ", " + "category=" + category + ", " + "components=" + components + ", " + "status=" + status + ", " + "rejectedReason=" + rejectedReason + ", " + "quality=" + quality + ", " + "createdAt=" + createdAt + ", " + "updatedAt=" + updatedAt + "}";
    }
}
