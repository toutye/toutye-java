package com.toutye;

import java.time.Instant;
import java.util.Map;

/** Small shared helpers for the resource classes. */
final class Paging {
    private Paging() {
    }

    static void setBefore(Map<String, String> query, Instant before) {
        if (before == null) {
            query.remove("before");
        } else {
            query.put("before", Json.formatInstant(before));
        }
    }

    static String key(RequestOptions options) {
        return options == null ? null : options.getIdempotencyKey();
    }
}
