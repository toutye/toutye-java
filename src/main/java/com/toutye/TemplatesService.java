package com.toutye;

import com.toutye.model.Deleted;
import com.toutye.model.Template;
import com.toutye.model.TemplateList;
import com.toutye.param.TemplateCreateParams;
import com.toutye.param.TemplateListParams;
import java.util.Map;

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
     * Submits a template to WhatsApp for review. The API reads no idempotency key here, so the call is not retried.
     *
     * @param params the params
     * @param options the options, or null
     * @return the answer
     */
    public Template create(TemplateCreateParams params, RequestOptions options) {
        return r.json("POST", "/v1/templates", null, params, Template.class, null);
    }

    /**
     * One page of templates, newest first.
     *
     * @return the answer
     */
    public TemplateList list() {
        return list(null);
    }

    /**
     * One page of templates, newest first.
     *
     * @param params the params, or null
     * @return the answer
     */
    public TemplateList list(TemplateListParams params) {
        return r.json("GET", "/v1/templates", params == null ? null : params.toQueryParams(), null, TemplateList.class, null);
    }

    /**
     * Every template, page after page, fetched as you iterate.
     *
     * @return the items
     */
    public AutoPagingIterable<Template> listAutoPaging() {
        return listAutoPaging(null);
    }

    /**
     * Every template matching the filters, page after page, fetched as you iterate.
     *
     * @param params filters, or null
     * @return the items
     */
    public AutoPagingIterable<Template> listAutoPaging(TemplateListParams params) {
        TemplateListParams p = params == null ? TemplateListParams.builder().build() : params;
        return new AutoPagingIterable<>((before, beforeId) -> {
            Map<String, String> q = p.toQueryParams();
            Paging.setCursor(q, before, beforeId);
            TemplateList page = r.json("GET", "/v1/templates", q, null, TemplateList.class, null);
            return new AutoPagingIterable.Page<>(page.getData(), page.hasMore());
        }, p.getBefore(), p.getBeforeId(), Template::getCreatedAt, Template::getId);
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
