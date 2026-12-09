package com.toutye;

import com.toutye.model.Wallet;

/**
 * Your wallet: {@code /v1/wallet}.
 */
public final class WalletService {
    private final Requester r;

    WalletService(Requester r) {
        this.r = r;
    }

    /**
     * Your wallet.
     *
     * @return the answer
     */
    public Wallet get() {
        return r.json("GET", "/v1/wallet", null, null, Wallet.class, null);
    }
}
