package com.toutye;

import com.toutye.model.Deleted;
import com.toutye.model.WebhookEndpoint;
import com.toutye.model.WebhookEndpointCreated;
import com.toutye.model.WebhookEndpointList;
import com.toutye.param.WebhookEndpointCreateParams;

/**
 * Webhook endpoints: {@code /v1/webhook-endpoints}.
 */
public final class WebhookEndpointsService {
    private final Requester r;

    WebhookEndpointsService(Requester r) {
        this.r = r;
    }

    /**
     * Adds an address that receives events. The answer carries the signing secret, shown only once.
     *
     * @param params the params
     * @return the answer
     */
    public WebhookEndpointCreated create(WebhookEndpointCreateParams params) {
        return create(params, null);
    }

    /**
     * Adds an address that receives events. The answer carries the signing secret, shown only once. The API reads no idempotency key here, so the call is not retried.
     *
     * @param params the params
     * @param options the options, or null
     * @return the answer
     */
    public WebhookEndpointCreated create(WebhookEndpointCreateParams params, RequestOptions options) {
        return r.json("POST", "/v1/webhook-endpoints", null, params, WebhookEndpointCreated.class, null);
    }

    /**
     * Your webhook endpoints.
     *
     * @return the answer
     */
    public WebhookEndpointList list() {
        return r.json("GET", "/v1/webhook-endpoints", null, null, WebhookEndpointList.class, null);
    }

    /**
     * Every endpoint. This list is not paged: one call, made as you iterate.
     *
     * @return the items
     */
    public AutoPagingIterable<WebhookEndpoint> listAutoPaging() {
        return new AutoPagingIterable<>((before, beforeId) -> new AutoPagingIterable.Page<>(list().getData(), false),
            null, null, WebhookEndpoint::getCreatedAt, WebhookEndpoint::getId);
    }

    /**
     * Sends a verification event to an endpoint.
     *
     * @param id the id
     * @return the answer
     */
    public WebhookEndpoint verify(String id) {
        return verify(id, null);
    }

    /**
     * Sends a verification event to an endpoint. The API reads no idempotency key here, so the call is not retried.
     *
     * @param id the id
     * @param options the options, or null
     * @return the answer
     */
    public WebhookEndpoint verify(String id, RequestOptions options) {
        return r.json("POST", "/v1/webhook-endpoints/" + Requester.id(id) + "/verify", null, null, WebhookEndpoint.class, null);
    }

    /**
     * Deletes an endpoint. The answer counts the waiting events it will not get.
     *
     * @param id the id
     * @return the answer
     */
    public Deleted delete(String id) {
        return r.json("DELETE", "/v1/webhook-endpoints/" + Requester.id(id), null, null, Deleted.class, null);
    }
}
