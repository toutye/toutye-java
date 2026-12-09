package com.toutye;

import com.toutye.model.NumberList;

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
}
