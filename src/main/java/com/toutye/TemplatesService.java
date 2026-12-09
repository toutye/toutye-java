package com.toutye;

import com.toutye.model.Deleted;
import com.toutye.model.Template;
import com.toutye.model.TemplateList;
import com.toutye.param.TemplateCreateParams;
import com.toutye.param.TemplateListParams;

/**
 * Message templates: {@code /v1/templates}.
 */
public final class TemplatesService {
    private final Requester r;

    TemplatesService(Requester r) {
        this.r = r;
    }

    /**
     * Submits a template to WhatsApp for review.
     *
     * @param params the params
     * @return the answer
     */
    public Template create(TemplateCreateParams params) {
        return create(params, null);
    }

    /**
     * Submits a template to WhatsApp for review. With request options (an idempotency key makes it safe to retry).
     *
     * @param params the params
     * @param options the options, or null
     * @return the answer
     */
    public Template create(TemplateCreateParams params, RequestOptions options) {
        return r.json("POST", "/v1/templates", null, params, Template.class, Paging.key(options));
    }

    /**
     * Your templates.
     *
     * @return the answer
     */
    public TemplateList list() {
        return list(null);
    }

    /**
     * Your templates.
     *
     * @param params the params, or null
     * @return the answer
     */
    public TemplateList list(TemplateListParams params) {
        return r.json("GET", "/v1/templates", params == null ? null : params.toQueryParams(), null, TemplateList.class, null);
    }

    /**
     * A template.
     *
     * @param id the id
     * @return the answer
     */
    public Template get(String id) {
        return r.json("GET", "/v1/templates/" + Requester.id(id), null, null, Template.class, null);
    }

    /**
     * Deletes a template.
     *
     * @param id the id
     * @return the answer
     */
    public Deleted delete(String id) {
        return r.json("DELETE", "/v1/templates/" + Requester.id(id), null, null, Deleted.class, null);
    }
}
