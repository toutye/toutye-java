package com.toutye.param;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Objects;

/**
 * What files.upload sends: the file's name, its content type and its bytes.
 */
public final class FileUploadParams {
    /** The content type sent when none is given. */
    public static final String DEFAULT_CONTENT_TYPE = "application/octet-stream";

    private final String name;
    private final String contentType;
    private final byte[] bytes;

    private FileUploadParams(Builder b) {
        this.name = b.name;
        this.contentType = b.contentType == null ? DEFAULT_CONTENT_TYPE : b.contentType;
        this.bytes = b.bytes == null ? new byte[0] : b.bytes;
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
     * The file name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * The content type, such as image/jpeg.
     *
     * @return the content type
     */
    public String getContentType() {
        return contentType;
    }

    /**
     * The file's bytes.
     *
     * @return a copy of the bytes
     */
    public byte[] getBytes() {
        return bytes.clone();
    }

    @Override
    public String toString() {
        return "FileUploadParams{name=" + name + ", contentType=" + contentType + ", size=" + bytes.length + "}";
    }

    /**
     * Builds {@link FileUploadParams}.
     */
    public static final class Builder {
        private String name;
        private String contentType;
        private byte[] bytes;

        private Builder() {
        }

        /**
         * The file name (1 to 200 characters).
         *
         * @param name the name
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The content type; default application/octet-stream.
         *
         * @param contentType the content type
         * @return this builder
         */
        public Builder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        /**
         * The file's bytes.
         *
         * @param bytes the bytes
         * @return this builder
         */
        public Builder bytes(byte[] bytes) {
            this.bytes = bytes == null ? null : bytes.clone();
            return this;
        }

        /**
         * The file's bytes, read now from a stream (the stream is not closed).
         *
         * @param in the stream
         * @return this builder
         */
        public Builder data(InputStream in) {
            try {
                this.bytes = Objects.requireNonNull(in, "in").readAllBytes();
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public FileUploadParams build() {
            return new FileUploadParams(this);
        }
    }
}
