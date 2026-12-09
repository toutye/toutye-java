package com.toutye;

import java.time.Instant;
import java.util.Map;

/** Small shared helpers for the resource classes. */
final class Paging {
    private Paging() {
    }

    /** Sets (or removes) the before and beforeId cursor of a list query. */
    static void setCursor(Map<String, String> query, Instant before, String beforeId) {
        if (before == null) {
            query.remove("before");
        } else {
            query.put("before", Json.formatInstant(before));
        }
        if (beforeId == null) {
            query.remove("beforeId");
        } else {
            query.put("beforeId", beforeId);
        }
    }

    static String key(RequestOptions options) {
        return options == null ? null : options.getIdempotencyKey();
    }
}
