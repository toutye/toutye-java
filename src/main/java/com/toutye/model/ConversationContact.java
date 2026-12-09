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
    @JsonProperty("name")
    private String name;

    private ConversationContact() {
    }

    /**
     * The phone.
     *
     * @return the phone
     */
    public String getPhone() {
        return phone;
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
        return "ConversationContact{" + "phone=" + phone + ", " + "name=" + name + "}";
    }
}
