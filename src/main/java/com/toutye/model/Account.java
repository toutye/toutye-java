package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

/**
 * Your Toutye account.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Account {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("country")
    private String country;
    @JsonProperty("offer")
    private String offer;
    @JsonProperty("status")
    private String status;
    @JsonProperty("language")
    private String language;
    @JsonProperty("timezone")
    private String timezone;
    @JsonProperty("currency")
    private String currency;
    @JsonProperty("keyMode")
    private String keyMode;
    @JsonProperty("createdAt")
    private Instant createdAt;

    private Account() {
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
     * ISO country code.
     *
     * @return the country
     */
    public String getCountry() {
        return country;
    }

    /**
     * self_service, assisted or managed.
     *
     * @return the offer
     */
    public String getOffer() {
        return offer;
    }

    /**
     * active, suspended or closed.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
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
     * The timezone.
     *
     * @return the timezone
     */
    public String getTimezone() {
        return timezone;
    }

    /**
     * The wallet currency: USD, EUR or XOF.
     *
     * @return the currency
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * The mode of the key that made this call.
     *
     * @return the keyMode
     */
    public String getKeyMode() {
        return keyMode;
    }

    /**
     * When the account was opened.
     *
     * @return the createdAt
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Account{" + "id=" + id + ", " + "name=" + name + ", " + "country=" + country + ", " + "offer=" + offer + ", " + "status=" + status + ", " + "language=" + language + ", " + "timezone=" + timezone + ", " + "currency=" + currency + ", " + "keyMode=" + keyMode + ", " + "createdAt=" + createdAt + "}";
    }
}
