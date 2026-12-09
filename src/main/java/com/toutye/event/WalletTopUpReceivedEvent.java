package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code wallet.top_up_received} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WalletTopUpReceivedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "wallet.top_up_received";

    @JsonProperty("data")
    private WalletTopUpReceivedData data;

    private WalletTopUpReceivedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public WalletTopUpReceivedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "WalletTopUpReceivedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
