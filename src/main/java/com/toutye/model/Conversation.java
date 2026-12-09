package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

/**
 * A conversation with one person on one of your numbers.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Conversation {
    @JsonProperty("id")
    private String id;
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("contactId")
    private String contactId;
    @JsonProperty("contact")
    private ConversationContact contact;
    @JsonProperty("status")
    private String status;
    @JsonProperty("handler")
    private String handler;
    @JsonProperty("assigneeId")
    private String assigneeId;
    @JsonProperty("teamId")
    private String teamId;
    @JsonProperty("priority")
    private String priority;
    @JsonProperty("tags")
    private List<String> tags;
    @JsonProperty("lastInboundAt")
    private Instant lastInboundAt;
    @JsonProperty("lastMessageAt")
    private Instant lastMessageAt;
    @JsonProperty("closedAt")
    private Instant closedAt;
    @JsonProperty("createdAt")
    private Instant createdAt;

    protected Conversation() {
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
     * The number this conversation is on.
     *
     * @return the numberId
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The contactId.
     *
     * @return the contactId
     */
    public String getContactId() {
        return contactId;
    }

    /**
     * The person's phone and name.
     *
     * @return the contact
     */
    public ConversationContact getContact() {
        return contact;
    }

    /**
     * open, snoozed or closed.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Who answers now: human, assistant or bot.
     *
     * @return the handler
     */
    public String getHandler() {
        return handler;
    }

    /**
     * The team member it is assigned to.
     *
     * @return the assigneeId
     */
    public String getAssigneeId() {
        return assigneeId;
    }

    /**
     * The team it is routed to.
     *
     * @return the teamId
     */
    public String getTeamId() {
        return teamId;
    }

    /**
     * low, normal, high or urgent.
     *
     * @return the priority
     */
    public String getPriority() {
        return priority;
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
     * When the person last wrote: the 24-hour service window runs from here.
     *
     * @return the lastInboundAt
     */
    public Instant getLastInboundAt() {
        return lastInboundAt;
    }

    /**
     * When the last message went either way.
     *
     * @return the lastMessageAt
     */
    public Instant getLastMessageAt() {
        return lastMessageAt;
    }

    /**
     * When it was closed.
     *
     * @return the closedAt
     */
    public Instant getClosedAt() {
        return closedAt;
    }

    /**
     * When it opened.
     *
     * @return the createdAt
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    String fieldsString() {
        return "id=" + id + ", " + "numberId=" + numberId + ", " + "contactId=" + contactId + ", " + "contact=" + contact + ", " + "status=" + status + ", " + "handler=" + handler + ", " + "assigneeId=" + assigneeId + ", " + "teamId=" + teamId + ", " + "priority=" + priority + ", " + "tags=" + tags + ", " + "lastInboundAt=" + lastInboundAt + ", " + "lastMessageAt=" + lastMessageAt + ", " + "closedAt=" + closedAt + ", " + "createdAt=" + createdAt;
    }

    @Override
    public String toString() {
        return "Conversation{" + fieldsString() + "}";
    }
}
