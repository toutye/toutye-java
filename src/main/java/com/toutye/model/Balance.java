package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The wallet balance.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Balance {
    @JsonProperty("currency")
    private String currency;
    @JsonProperty("availableMicros")
    private long availableMicros;
    @JsonProperty("heldMicros")
    private long heldMicros;
    @JsonProperty("available")
    private String available;

    private Balance() {
    }

    /**
     * The currency.
     *
     * @return the currency
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * What you can spend now, in micros.
     *
     * @return the availableMicros
     */
    public long getAvailableMicros() {
        return availableMicros;
    }

    /**
     * Money held for sent messages until Meta reports on them, in micros.
     *
     * @return the heldMicros
     */
    public long getHeldMicros() {
        return heldMicros;
    }

    /**
     * The available amount, written for people, like $12.50.
     *
     * @return the available
     */
    public String getAvailable() {
        return available;
    }

    @Override
    public String toString() {
        return "Balance{" + "currency=" + currency + ", " + "availableMicros=" + availableMicros + ", " + "heldMicros=" + heldMicros + ", " + "available=" + available + "}";
    }
}
