package com.toutye;

import com.toutye.model.File;
import com.toutye.param.FileUploadParams;
import java.util.Collections;
import java.util.Objects;

/**
 * Files: {@code /v1/files}.
 */
public final class FilesService {
    private final Requester r;

    FilesService(Requester r) {
        this.r = r;
    }

    /**
     * Uploads a file to send as media. The body is the raw bytes with the given content type.
     *
     * @param params the file
     * @return the stored file
     */
    public File upload(FileUploadParams params) {
        return upload(params, null);
    }

    /**
     * Uploads a file, with request options (an idempotency key makes it safe to retry).
     *
     * @param params the file
     * @param options the options, or null
     * @return the stored file
     */
    public File upload(FileUploadParams params, RequestOptions options) {
        Objects.requireNonNull(params, "params");
        return r.raw("POST", "/v1/files", Collections.singletonMap("name", params.getName()), params.getBytes(),
            params.getContentType(), File.class, Paging.key(options));
    }
}
