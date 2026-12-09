package com.toutye;

import com.toutye.model.Account;
import com.toutye.model.Balance;

/**
 * Your account: {@code /v1/account}.
 */
public final class AccountService {
    private final Requester r;

    AccountService(Requester r) {
        this.r = r;
    }

    /**
     * Your account.
     *
     * @return the answer
     */
    public Account get() {
        return r.json("GET", "/v1/account", null, null, Account.class, null);
    }

    /**
     * Your wallet balance.
     *
     * @return the answer
     */
    public Balance balance() {
        return r.json("GET", "/v1/account/balance", null, null, Balance.class, null);
    }
}
