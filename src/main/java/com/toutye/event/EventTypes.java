package com.toutye.event;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The event types this library knows, by their {@code type}.
 */
public final class EventTypes {
    private static final Map<String, Class<? extends WebhookEvent>> TYPES;

    static {
        Map<String, Class<? extends WebhookEvent>> m = new LinkedHashMap<>();
        m.put(MessageReceivedEvent.TYPE, MessageReceivedEvent.class);
        m.put(MessageSentEvent.TYPE, MessageSentEvent.class);
        m.put(MessageDeliveredEvent.TYPE, MessageDeliveredEvent.class);
        m.put(MessageReadEvent.TYPE, MessageReadEvent.class);
        m.put(MessageFailedEvent.TYPE, MessageFailedEvent.class);
        m.put(ConversationOpenedEvent.TYPE, ConversationOpenedEvent.class);
        m.put(ConversationClosedEvent.TYPE, ConversationClosedEvent.class);
        m.put(ContactOptedOutEvent.TYPE, ContactOptedOutEvent.class);
        m.put(ContactOptedInEvent.TYPE, ContactOptedInEvent.class);
        m.put(ContactErasedEvent.TYPE, ContactErasedEvent.class);
        m.put(ContactBlockLiftedEvent.TYPE, ContactBlockLiftedEvent.class);
        m.put(TemplateStatusChangedEvent.TYPE, TemplateStatusChangedEvent.class);
        m.put(CampaignFinishedEvent.TYPE, CampaignFinishedEvent.class);
        m.put(NumberStatusChangedEvent.TYPE, NumberStatusChangedEvent.class);
        m.put(NumberQualityChangedEvent.TYPE, NumberQualityChangedEvent.class);
        m.put(WalletLowBalanceEvent.TYPE, WalletLowBalanceEvent.class);
        m.put(WalletTopUpReceivedEvent.TYPE, WalletTopUpReceivedEvent.class);
        m.put(EndpointVerificationEvent.TYPE, EndpointVerificationEvent.class);
        m.put(WebhookTestEvent.TYPE, WebhookTestEvent.class);
        TYPES = Collections.unmodifiableMap(m);
    }

    private EventTypes() {
    }

    /**
     * The class for an event type.
     *
     * @param type the event's {@code type}
     * @return its class, or null for a type this library does not know
     */
    public static Class<? extends WebhookEvent> classFor(String type) {
        return TYPES.get(type);
    }

    /**
     * Every known event type and its class.
     *
     * @return an unmodifiable map
     */
    public static Map<String, Class<? extends WebhookEvent>> all() {
        return TYPES;
    }
}
