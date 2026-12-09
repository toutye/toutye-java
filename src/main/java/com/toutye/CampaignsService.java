package com.toutye;

import com.toutye.model.Campaign;
import com.toutye.model.CampaignList;
import com.toutye.param.CampaignCreateParams;
import com.toutye.param.CampaignListParams;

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
     * Creates a campaign. With request options (an idempotency key makes it safe to retry).
     *
     * @param params the params
     * @param options the options, or null
     * @return the answer
     */
    public Campaign create(CampaignCreateParams params, RequestOptions options) {
        return r.json("POST", "/v1/campaigns", null, params, Campaign.class, Paging.key(options));
    }

    /**
     * Your campaigns.
     *
     * @return the answer
     */
    public CampaignList list() {
        return list(null);
    }

    /**
     * Your campaigns.
     *
     * @param params the params, or null
     * @return the answer
     */
    public CampaignList list(CampaignListParams params) {
        return r.json("GET", "/v1/campaigns", params == null ? null : params.toQueryParams(), null, CampaignList.class, null);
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
     * Launches a campaign. With request options (an idempotency key makes it safe to retry).
     *
     * @param id the id
     * @param options the options, or null
     * @return the answer
     */
    public Campaign launch(String id, RequestOptions options) {
        return r.json("POST", "/v1/campaigns/" + Requester.id(id) + "/launch", null, null, Campaign.class, Paging.key(options));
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
     * Pauses a running campaign. With request options (an idempotency key makes it safe to retry).
     *
     * @param id the id
     * @param options the options, or null
     * @return the answer
     */
    public Campaign pause(String id, RequestOptions options) {
        return r.json("POST", "/v1/campaigns/" + Requester.id(id) + "/pause", null, null, Campaign.class, Paging.key(options));
    }
}
