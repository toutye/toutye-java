package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * The data of a ContactOptedOut.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactOptedOutData {
    @JsonProperty("contactId")
    private String contactId;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("source")
    private String source;
    @JsonProperty("cancelledMessageIds")
    private List<String> cancelledMessageIds;
    @JsonProperty("linkId")
    private String linkId;

    private ContactOptedOutData() {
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
     * The phone.
     *
     * @return the phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * console, api, keyword, opt_in_link, import or campaign.
     *
     * @return the source
     */
    public String getSource() {
        return source;
    }

    /**
     * Scheduled marketing messages cancelled by the opt-out.
     *
     * @return the cancelledMessageIds
     */
    public List<String> getCancelledMessageIds() {
        return cancelledMessageIds == null ? Collections.emptyList() : Collections.unmodifiableList(cancelledMessageIds);
    }

    /**
     * The opt-in link used.
     *
     * @return the linkId
     */
    public String getLinkId() {
        return linkId;
    }

    @Override
    public String toString() {
        return "ContactOptedOutData{" + "contactId=" + contactId + ", " + "phone=" + phone + ", " + "source=" + source + ", " + "cancelledMessageIds=" + cancelledMessageIds + ", " + "linkId=" + linkId + "}";
    }
}
