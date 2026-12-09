package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a WalletLowBalance.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WalletLowBalanceData {
    @JsonProperty("balanceMicros")
    private long balanceMicros;
    @JsonProperty("thresholdMicros")
    private long thresholdMicros;
    @JsonProperty("currency")
    private String currency;

    private WalletLowBalanceData() {
    }

    /**
     * The balanceMicros.
     *
     * @return the balanceMicros
     */
    public long getBalanceMicros() {
        return balanceMicros;
    }

    /**
     * The thresholdMicros.
     *
     * @return the thresholdMicros
     */
    public long getThresholdMicros() {
        return thresholdMicros;
    }

    /**
     * The currency.
     *
     * @return the currency
     */
    public String getCurrency() {
        return currency;
    }

    @Override
    public String toString() {
        return "WalletLowBalanceData{" + "balanceMicros=" + balanceMicros + ", " + "thresholdMicros=" + thresholdMicros + ", " + "currency=" + currency + "}";
    }
}
