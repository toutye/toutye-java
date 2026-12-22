package com.toutye;

import com.toutye.model.Campaign;
import com.toutye.model.CampaignList;
import com.toutye.param.CampaignCreateParams;
import com.toutye.param.CampaignListParams;
import java.util.Map;

/**
 * Campaigns: {@code /v1/campaigns}.
 */
public final class CampaignsService {
    private final Requester r;

    CampaignsService(Requester r) {
        this.r = r;
    }

    /**
     * Creates a campaign.
     *
     * @param params the params
     * @return the answer
     */
    public Campaign create(CampaignCreateParams params) {
        return create(params, null);
    }

    /**
     * Creates a campaign. The API reads no idempotency key here, so the call is not retried.
     *
     * @param params the params
     * @param options the options, or null
     * @return the answer
     */
    public Campaign create(CampaignCreateParams params, RequestOptions options) {
        return r.json("POST", "/v1/campaigns", null, params, Campaign.class, null);
    }

    /**
     * One page of campaigns, newest first.
     *
     * @return the answer
     */
    public CampaignList list() {
        return list(null);
    }

    /**
     * One page of campaigns, newest first.
     *
     * @param params the params, or null
     * @return the answer
     */
    public CampaignList list(CampaignListParams params) {
        return r.json("GET", "/v1/campaigns", params == null ? null : params.toQueryParams(), null, CampaignList.class, null);
    }

    /**
     * Every campaign, page after page, fetched as you iterate.
     *
     * @return the items
     */
    public AutoPagingIterable<Campaign> listAutoPaging() {
        return listAutoPaging(null);
    }

    /**
     * Every campaign matching the filters, page after page, fetched as you iterate.
     *
     * @param params filters, or null
     * @return the items
     */
    public AutoPagingIterable<Campaign> listAutoPaging(CampaignListParams params) {
        CampaignListParams p = params == null ? CampaignListParams.builder().build() : params;
        return new AutoPagingIterable<>((before, beforeId) -> {
            Map<String, String> q = p.toQueryParams();
            Paging.setCursor(q, before, beforeId);
            CampaignList page = r.json("GET", "/v1/campaigns", q, null, CampaignList.class, null);
            return new AutoPagingIterable.Page<>(page.getData(), page.hasMore());
        }, p.getBefore(), p.getBeforeId(), Campaign::getCreatedAt, Campaign::getId);
    }

    /**
     * A campaign.
     *
     * @param id the id
     * @return the answer
     */
    public Campaign get(String id) {
        return r.json("GET", "/v1/campaigns/" + Requester.id(id), null, null, Campaign.class, null);
    }

    /**
     * Launches a campaign.
     *
     * @param id the id
     * @return the answer
     */
    public Campaign launch(String id) {
        return launch(id, null);
    }

    /**
     * Launches a campaign. The API reads no idempotency key here, so the call is not retried.
     *
     * @param id the id
     * @param options the options, or null
     * @return the answer
     */
    public Campaign launch(String id, RequestOptions options) {
        return r.json("POST", "/v1/campaigns/" + Requester.id(id) + "/launch", null, null, Campaign.class, null);
    }

    /**
     * Pauses a running campaign.
     *
     * @param id the id
     * @return the answer
     */
    public Campaign pause(String id) {
        return pause(id, null);
    }

    /**
     * Pauses a running campaign. The API reads no idempotency key here, so the call is not retried.
     *
     * @param id the id
     * @param options the options, or null
     * @return the answer
     */
    public Campaign pause(String id, RequestOptions options) {
        return r.json("POST", "/v1/campaigns/" + Requester.id(id) + "/pause", null, null, Campaign.class, null);
    }

    /**
     * Stops a scheduled, running or paused campaign for good.
     *
     * @param id the id
     * @return the answer
     */
    public Campaign cancel(String id) {
        return r.json("POST", "/v1/campaigns/" + Requester.id(id) + "/cancel", null, null, Campaign.class, null);
    }
}
