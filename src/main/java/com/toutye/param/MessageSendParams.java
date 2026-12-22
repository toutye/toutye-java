package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * What messages.send sends.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class MessageSendParams {
    @JsonProperty("from")
    private final String from;
    @JsonProperty("to")
    private final String to;
    @JsonProperty("conversationId")
    private final String conversationId;
    @JsonProperty("type")
    private final String type;
    @JsonProperty("text")
    private final TextContent text;
    @JsonProperty("image")
    private final MediaContent image;
    @JsonProperty("video")
    private final MediaContent video;
    @JsonProperty("audio")
    private final MediaContent audio;
    @JsonProperty("document")
    private final MediaContent document;
    @JsonProperty("sticker")
    private final MediaContent sticker;
    @JsonProperty("location")
    private final LocationContent location;
    @JsonProperty("contacts")
    private final List<Map<String, Object>> contacts;
    @JsonProperty("interactive")
    private final Map<String, Object> interactive;
    @JsonProperty("reaction")
    private final ReactionContent reaction;
    @JsonProperty("template")
    private final TemplateContent template;
    @JsonProperty("scheduledAt")
    private final Instant scheduledAt;
    @JsonProperty("consent")
    private final MarketingConsent consent;
    @JsonProperty("clientRef")
    private final String clientRef;
    @JsonProperty("idempotencyKey")
    private final String idempotencyKey;

    private MessageSendParams(Builder b) {
        this.from = b.from;
        this.to = b.to;
        this.conversationId = b.conversationId;
        this.type = b.type;
        this.text = b.text;
        this.image = b.image;
        this.video = b.video;
        this.audio = b.audio;
        this.document = b.document;
        this.sticker = b.sticker;
        this.location = b.location;
        this.contacts = b.contacts == null ? null : Collections.unmodifiableList(new ArrayList<>(b.contacts));
        this.interactive = b.interactive == null ? null : Collections.unmodifiableMap(new LinkedHashMap<>(b.interactive));
        this.reaction = b.reaction;
        this.template = b.template;
        this.scheduledAt = b.scheduledAt;
        this.consent = b.consent;
        this.clientRef = b.clientRef;
        this.idempotencyKey = b.idempotencyKey;
    }

    /**
     * A new builder.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder holding these values, to make a changed copy.
     *
     * @return the builder
     */
    public Builder toBuilder() {
        return new Builder()
            .from(from)
            .to(to)
            .conversationId(conversationId)
            .type(type)
            .text(text)
            .image(image)
            .video(video)
            .audio(audio)
            .document(document)
            .sticker(sticker)
            .location(location)
            .contacts(contacts)
            .interactive(interactive)
            .reaction(reaction)
            .template(template)
            .scheduledAt(scheduledAt)
            .consent(consent)
            .clientRef(clientRef)
            .idempotencyKey(idempotencyKey);
    }

    /**
     * The id of your number that sends (numbers.list).
     *
     * @return the from, or null when unset
     */
    public String getFrom() {
        return from;
    }

    /**
     * The recipient's phone in international form, such as +2250700000000.
     *
     * @return the to, or null when unset
     */
    public String getTo() {
        return to;
    }

    /**
     * Reply in this conversation instead of giving from and to.
     *
     * @return the conversationId, or null when unset
     */
    public String getConversationId() {
        return conversationId;
    }

    /**
     * text, image, video, audio, document, sticker, location, contacts, interactive, reaction or template.
     *
     * @return the type, or null when unset
     */
    public String getType() {
        return type;
    }

    /**
     * The text, for type text.
     *
     * @return the text, or null when unset
     */
    public TextContent getText() {
        return text;
    }

    /**
     * The image, for type image.
     *
     * @return the image, or null when unset
     */
    public MediaContent getImage() {
        return image;
    }

    /**
     * The video, for type video.
     *
     * @return the video, or null when unset
     */
    public MediaContent getVideo() {
        return video;
    }

    /**
     * The audio, for type audio.
     *
     * @return the audio, or null when unset
     */
    public MediaContent getAudio() {
        return audio;
    }

    /**
     * The document, for type document.
     *
     * @return the document, or null when unset
     */
    public MediaContent getDocument() {
        return document;
    }

    /**
     * The sticker, for type sticker.
     *
     * @return the sticker, or null when unset
     */
    public MediaContent getSticker() {
        return sticker;
    }

    /**
     * The location, for type location.
     *
     * @return the location, or null when unset
     */
    public LocationContent getLocation() {
        return location;
    }

    /**
     * Contact cards in WhatsApp Cloud API form, for type contacts.
     *
     * @return the contacts, or null when unset
     */
    public List<Map<String, Object>> getContacts() {
        return contacts;
    }

    /**
     * Buttons or a list in WhatsApp Cloud API form, for type interactive.
     *
     * @return the interactive, or null when unset
     */
    public Map<String, Object> getInteractive() {
        return interactive;
    }

    /**
     * The reaction, for type reaction.
     *
     * @return the reaction, or null when unset
     */
    public ReactionContent getReaction() {
        return reaction;
    }

    /**
     * The template, for type template.
     *
     * @return the template, or null when unset
     */
    public TemplateContent getTemplate() {
        return template;
    }

    /**
     * Send at this time instead of now.
     *
     * @return the scheduledAt, or null when unset
     */
    public Instant getScheduledAt() {
        return scheduledAt;
    }

    /**
     * States that this person agreed to marketing. Not with a test key.
     *
     * @return the consent, or null when unset
     */
    public MarketingConsent getConsent() {
        return consent;
    }

    /**
     * Your own reference, given back on the message.
     *
     * @return the clientRef, or null when unset
     */
    public String getClientRef() {
        return clientRef;
    }

    /**
     * Sending twice with the same key sends once.
     *
     * @return the idempotencyKey, or null when unset
     */
    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    @Override
    public String toString() {
        return "MessageSendParams{" + "from=" + from + ", " + "to=" + to + ", " + "conversationId=" + conversationId + ", " + "type=" + type + ", " + "text=" + text + ", " + "image=" + image + ", " + "video=" + video + ", " + "audio=" + audio + ", " + "document=" + document + ", " + "sticker=" + sticker + ", " + "location=" + location + ", " + "contacts=" + contacts + ", " + "interactive=" + interactive + ", " + "reaction=" + reaction + ", " + "template=" + template + ", " + "scheduledAt=" + scheduledAt + ", " + "consent=" + consent + ", " + "clientRef=" + clientRef + ", " + "idempotencyKey=" + idempotencyKey + "}";
    }

    /**
     * Builds {@link MessageSendParams}.
     */
    public static final class Builder {
        private String from;
        private String to;
        private String conversationId;
        private String type;
        private TextContent text;
        private MediaContent image;
        private MediaContent video;
        private MediaContent audio;
        private MediaContent document;
        private MediaContent sticker;
        private LocationContent location;
        private List<Map<String, Object>> contacts;
        private Map<String, Object> interactive;
        private ReactionContent reaction;
        private TemplateContent template;
        private Instant scheduledAt;
        private MarketingConsent consent;
        private String clientRef;
        private String idempotencyKey;

        private Builder() {
        }

        /**
         * The id of your number that sends (numbers.list).
         *
         * @param from the value, or null to unset
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * The recipient's phone in international form, such as +2250700000000.
         *
         * @param to the value, or null to unset
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * Reply in this conversation instead of giving from and to.
         *
         * @param conversationId the value, or null to unset
         * @return this builder
         */
        public Builder conversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        /**
         * text, image, video, audio, document, sticker, location, contacts, interactive, reaction or template.
         *
         * @param type the value, or null to unset
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The text, for type text.
         *
         * @param text the value, or null to unset
         * @return this builder
         */
        public Builder text(TextContent text) {
            this.text = text;
            return this;
        }

        /**
         * The image, for type image.
         *
         * @param image the value, or null to unset
         * @return this builder
         */
        public Builder image(MediaContent image) {
            this.image = image;
            return this;
        }

        /**
         * The video, for type video.
         *
         * @param video the value, or null to unset
         * @return this builder
         */
        public Builder video(MediaContent video) {
            this.video = video;
            return this;
        }

        /**
         * The audio, for type audio.
         *
         * @param audio the value, or null to unset
         * @return this builder
         */
        public Builder audio(MediaContent audio) {
            this.audio = audio;
            return this;
        }

        /**
         * The document, for type document.
         *
         * @param document the value, or null to unset
         * @return this builder
         */
        public Builder document(MediaContent document) {
            this.document = document;
            return this;
        }

        /**
         * The sticker, for type sticker.
         *
         * @param sticker the value, or null to unset
         * @return this builder
         */
        public Builder sticker(MediaContent sticker) {
            this.sticker = sticker;
            return this;
        }

        /**
         * The location, for type location.
         *
         * @param location the value, or null to unset
         * @return this builder
         */
        public Builder location(LocationContent location) {
            this.location = location;
            return this;
        }

        /**
         * Contact cards in WhatsApp Cloud API form, for type contacts.
         *
         * @param contacts the value, or null to unset
         * @return this builder
         */
        public Builder contacts(List<Map<String, Object>> contacts) {
            this.contacts = contacts;
            return this;
        }

        /**
         * Buttons or a list in WhatsApp Cloud API form, for type interactive.
         *
         * @param interactive the value, or null to unset
         * @return this builder
         */
        public Builder interactive(Map<String, Object> interactive) {
            this.interactive = interactive;
            return this;
        }

        /**
         * The reaction, for type reaction.
         *
         * @param reaction the value, or null to unset
         * @return this builder
         */
        public Builder reaction(ReactionContent reaction) {
            this.reaction = reaction;
            return this;
        }

        /**
         * The template, for type template.
         *
         * @param template the value, or null to unset
         * @return this builder
         */
        public Builder template(TemplateContent template) {
            this.template = template;
            return this;
        }

        /**
         * Send at this time instead of now.
         *
         * @param scheduledAt the value, or null to unset
         * @return this builder
         */
        public Builder scheduledAt(Instant scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }

        /**
         * States that this person agreed to marketing. Not with a test key.
         *
         * @param consent the value, or null to unset
         * @return this builder
         */
        public Builder consent(MarketingConsent consent) {
            this.consent = consent;
            return this;
        }

        /**
         * Your own reference, given back on the message.
         *
         * @param clientRef the value, or null to unset
         * @return this builder
         */
        public Builder clientRef(String clientRef) {
            this.clientRef = clientRef;
            return this;
        }

        /**
         * Sending twice with the same key sends once.
         *
         * @param idempotencyKey the value, or null to unset
         * @return this builder
         */
        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public MessageSendParams build() {
            return new MessageSendParams(this);
        }
    }
}
