package com.toutye;

import com.toutye.model.NumberList;
import com.toutye.model.PhoneNumber;

/**
 * Your WhatsApp numbers: {@code /v1/numbers}.
 */
public final class NumbersService {
    private final Requester r;

    NumbersService(Requester r) {
        this.r = r;
    }

    /**
     * Your numbers.
     *
     * @return the answer
     */
    public NumberList list() {
        return r.json("GET", "/v1/numbers", null, null, NumberList.class, null);
    }

    /**
     * Every number. This list is not paged: one call, made as you iterate.
     *
     * @return the items
     */
    public AutoPagingIterable<PhoneNumber> listAutoPaging() {
        return new AutoPagingIterable<>((before, beforeId) -> new AutoPagingIterable.Page<>(list().getData(), false),
            null, null, n -> null, PhoneNumber::getId);
    }
}
