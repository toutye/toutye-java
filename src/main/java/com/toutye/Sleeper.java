package com.toutye;

import java.time.Duration;

/** Waits between attempts; replaced in tests. */
interface Sleeper {
    Sleeper DEFAULT = d -> Thread.sleep(d.toMillis());

    void sleep(Duration duration) throws InterruptedException;
}
