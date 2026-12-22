package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The person in a conversation.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ConversationContact {
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("username")
    private String username;
    @JsonProperty("name")
    private String name;

    private ConversationContact() {
    }

    /**
     * The phone; null when they share no phone, or were erased.
     *
     * @return the phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Their WhatsApp username, without @; null when they have none.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * The name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ConversationContact{" + "phone=" + phone + ", " + "username=" + username + ", " + "name=" + name + "}";
    }
}
