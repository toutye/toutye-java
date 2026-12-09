package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An image, video, audio, document or sticker: give fileId (from files.upload) or link.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class MediaContent {
    @JsonProperty("fileId")
    private final String fileId;
    @JsonProperty("link")
    private final String link;
    @JsonProperty("caption")
    private final String caption;
    @JsonProperty("filename")
    private final String filename;

    private MediaContent(Builder b) {
        this.fileId = b.fileId;
        this.link = b.link;
        this.caption = b.caption;
        this.filename = b.filename;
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
            .fileId(fileId)
            .link(link)
            .caption(caption)
            .filename(filename);
    }

    /**
     * Media from an uploaded file.
     *
     * @param fileId the id files.upload returned
     * @return the content
     */
    public static MediaContent ofFileId(String fileId) {
        return builder().fileId(fileId).build();
    }

    /**
     * Media from an https address.
     *
     * @param link the address
     * @return the content
     */
    public static MediaContent ofLink(String link) {
        return builder().link(link).build();
    }

    /**
     * The id of a file uploaded with files.upload.
     *
     * @return the fileId, or null when unset
     */
    public String getFileId() {
        return fileId;
    }

    /**
     * An https address of the file.
     *
     * @return the link, or null when unset
     */
    public String getLink() {
        return link;
    }

    /**
     * A caption (image, video, document).
     *
     * @return the caption, or null when unset
     */
    public String getCaption() {
        return caption;
    }

    /**
     * The file name shown (document).
     *
     * @return the filename, or null when unset
     */
    public String getFilename() {
        return filename;
    }

    @Override
    public String toString() {
        return "MediaContent{" + "fileId=" + fileId + ", " + "link=" + link + ", " + "caption=" + caption + ", " + "filename=" + filename + "}";
    }

    /**
     * Builds {@link MediaContent}.
     */
    public static final class Builder {
        private String fileId;
        private String link;
        private String caption;
        private String filename;

        private Builder() {
        }

        /**
         * The id of a file uploaded with files.upload.
         *
         * @param fileId the value, or null to unset
         * @return this builder
         */
        public Builder fileId(String fileId) {
            this.fileId = fileId;
            return this;
        }

        /**
         * An https address of the file.
         *
         * @param link the value, or null to unset
         * @return this builder
         */
        public Builder link(String link) {
            this.link = link;
            return this;
        }

        /**
         * A caption (image, video, document).
         *
         * @param caption the value, or null to unset
         * @return this builder
         */
        public Builder caption(String caption) {
            this.caption = caption;
            return this;
        }

        /**
         * The file name shown (document).
         *
         * @param filename the value, or null to unset
         * @return this builder
         */
        public Builder filename(String filename) {
            this.filename = filename;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public MediaContent build() {
            return new MediaContent(this);
        }
    }
}
