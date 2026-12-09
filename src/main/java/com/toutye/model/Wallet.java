package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The wallet balance (older form of GET /v1/account/balance).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Wallet {
    @JsonProperty("currency")
    private String currency;
    @JsonProperty("availableMicros")
    private long availableMicros;
    @JsonProperty("heldMicros")
    private long heldMicros;

    private Wallet() {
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
     * Money held for sent messages, in micros.
     *
     * @return the heldMicros
     */
    public long getHeldMicros() {
        return heldMicros;
    }

    @Override
    public String toString() {
        return "Wallet{" + "currency=" + currency + ", " + "availableMicros=" + availableMicros + ", " + "heldMicros=" + heldMicros + "}";
    }
}
