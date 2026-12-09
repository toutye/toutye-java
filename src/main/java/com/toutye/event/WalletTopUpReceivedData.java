package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a WalletTopUpReceived.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WalletTopUpReceivedData {
    @JsonProperty("paymentId")
    private String paymentId;
    @JsonProperty("amountMicros")
    private long amountMicros;
    @JsonProperty("currency")
    private String currency;
    @JsonProperty("automatic")
    private boolean automatic;

    private WalletTopUpReceivedData() {
    }

    /**
     * The paymentId.
     *
     * @return the paymentId
     */
    public String getPaymentId() {
        return paymentId;
    }

    /**
     * The amountMicros.
     *
     * @return the amountMicros
     */
    public long getAmountMicros() {
        return amountMicros;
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
     * The automatic.
     *
     * @return the automatic
     */
    public boolean isAutomatic() {
        return automatic;
    }

    @Override
    public String toString() {
        return "WalletTopUpReceivedData{" + "paymentId=" + paymentId + ", " + "amountMicros=" + amountMicros + ", " + "currency=" + currency + ", " + "automatic=" + automatic + "}";
    }
}
