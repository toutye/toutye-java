package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * A person you message.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Contact {
    @JsonProperty("id")
    private String id;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("username")
    private String username;
    @JsonProperty("name")
    private String name;
    @JsonProperty("email")
    private String email;
    @JsonProperty("language")
    private String language;
    @JsonProperty("country")
    private String country;
    @JsonProperty("fields")
    private Map<String, String> fields;
    @JsonProperty("tags")
    private List<String> tags;
    @JsonProperty("consent")
    private String consent;
    @JsonProperty("optedOut")
    private boolean optedOut;
    @JsonProperty("restricted")
    private boolean restricted;
    @JsonProperty("lastSeenAt")
    private Instant lastSeenAt;
    @JsonProperty("erasedAt")
    private Instant erasedAt;
    @JsonProperty("createdAt")
    private Instant createdAt;
    @JsonProperty("updatedAt")
    private Instant updatedAt;

    private Contact() {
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
     * International form, like +2250700000000; null when they share no phone, or were erased.
     *
     * @return the phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Their WhatsApp username, without @; null when they have none.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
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
     * The email.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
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
     * ISO country code, from the phone.
     *
     * @return the country
     */
    public String getCountry() {
        return country;
    }

    /**
     * Your own fields, as names and values.
     *
     * @return the fields
     */
    public Map<String, String> getFields() {
        return fields == null ? Collections.emptyMap() : Collections.unmodifiableMap(fields);
    }

    /**
     * The tags.
     *
     * @return the tags
     */
    public List<String> getTags() {
        return tags == null ? Collections.emptyList() : Collections.unmodifiableList(tags);
    }

    /**
     * Marketing consent: granted, withdrawn or unknown.
     *
     * @return the consent
     */
    public String getConsent() {
        return consent;
    }

    /**
     * true when the person asked to get no marketing (STOP).
     *
     * @return the optedOut
     */
    public boolean isOptedOut() {
        return optedOut;
    }

    /**
     * true while a privacy restriction stops all processing.
     *
     * @return the restricted
     */
    public boolean isRestricted() {
        return restricted;
    }

    /**
     * When the person last wrote.
     *
     * @return the lastSeenAt
     */
    public Instant getLastSeenAt() {
        return lastSeenAt;
    }

    /**
     * When this person's data was erased, on their request; null for everyone else.
     *
     * @return the erasedAt
     */
    public Instant getErasedAt() {
        return erasedAt;
    }

    /**
     * When the contact was created.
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
        return "Contact{" + "id=" + id + ", " + "phone=" + phone + ", " + "username=" + username + ", " + "name=" + name + ", " + "email=" + email + ", " + "language=" + language + ", " + "country=" + country + ", " + "fields=" + fields + ", " + "tags=" + tags + ", " + "consent=" + consent + ", " + "optedOut=" + optedOut + ", " + "restricted=" + restricted + ", " + "lastSeenAt=" + lastSeenAt + ", " + "erasedAt=" + erasedAt + ", " + "createdAt=" + createdAt + ", " + "updatedAt=" + updatedAt + "}";
    }
}
