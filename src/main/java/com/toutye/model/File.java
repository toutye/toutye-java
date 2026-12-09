package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A file uploaded for messages.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class File {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("mime")
    private String mime;
    @JsonProperty("size")
    private long size;
    @JsonProperty("scan")
    private String scan;

    private File() {
    }

    /**
     * Use it as fileId when you send a message.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * The name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * The file's type, like image/jpeg.
     *
     * @return the mime
     */
    public String getMime() {
        return mime;
    }

    /**
     * Size in bytes.
     *
     * @return the size
     */
    public long getSize() {
        return size;
    }

    /**
     * Virus scan: pending or clean (an infected file is refused).
     *
     * @return the scan
     */
    public String getScan() {
        return scan;
    }

    @Override
    public String toString() {
        return "File{" + "id=" + id + ", " + "name=" + name + ", " + "mime=" + mime + ", " + "size=" + size + ", " + "scan=" + scan + "}";
    }
}
