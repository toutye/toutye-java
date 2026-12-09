package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code wallet.low_balance} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WalletLowBalanceEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "wallet.low_balance";

    @JsonProperty("data")
    private WalletLowBalanceData data;

    private WalletLowBalanceEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public WalletLowBalanceData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "WalletLowBalanceEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
