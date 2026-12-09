package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

/**
 * An event Toutye sends to your webhook endpoints. Each type has its own subclass with typed
 * data; a type this library does not know arrives as {@link UnknownEvent}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public abstract class WebhookEvent {
    @JsonProperty("id")
    private String id;
    @JsonProperty("type")
    private String type;
    @JsonProperty("created")
    private Instant created;

    WebhookEvent() {
    }

    WebhookEvent(String id, String type, Instant created) {
        this.id = id;
        this.type = type;
        this.created = created;
    }

    /**
     * The event's id; a delivery tried again keeps it, so skip ids you have seen.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * The event type, such as {@code message.delivered}.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * When it happened.
     *
     * @return the time
     */
    public Instant getCreated() {
        return created;
    }

    String fieldsString() {
        return "id=" + id + ", type=" + type + ", created=" + created;
    }
}
