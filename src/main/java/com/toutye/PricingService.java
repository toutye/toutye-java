package com.toutye;

import com.toutye.model.PriceQuote;
import com.toutye.param.PriceQuoteParams;
import java.util.Objects;

/**
 * Prices: {@code /v1/pricing}.
 */
public final class PricingService {
    private final Requester r;

    PricingService(Requester r) {
        this.r = r;
    }

    /**
     * What one message would cost.
     *
     * @param params the params
     * @return the answer
     */
    public PriceQuote quote(PriceQuoteParams params) {
        return r.json("GET", "/v1/pricing/quote", Objects.requireNonNull(params, "params").toQueryParams(), null, PriceQuote.class, null);
    }
}
