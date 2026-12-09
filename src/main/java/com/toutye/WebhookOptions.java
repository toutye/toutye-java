package com.toutye;

import java.time.Clock;
import java.time.Duration;
import java.util.Objects;

/**
 * Options for {@link Webhook#verify}.
 */
public final class WebhookOptions {
    /** The default tolerance: five minutes. */
    public static final Duration DEFAULT_TOLERANCE = Duration.ofSeconds(300);

    private final Duration tolerance;
    private final Clock clock;

    private WebhookOptions(Builder b) {
        this.tolerance = b.tolerance;
        this.clock = b.clock;
    }

    /**
     * A new builder.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * The default options: five minutes, the system clock.
     *
     * @return the options
     */
    public static WebhookOptions defaults() {
        return builder().build();
    }

    /**
     * How far the timestamp may be from now.
     *
     * @return the tolerance
     */
    public Duration getTolerance() {
        return tolerance;
    }

    /**
     * The clock that gives now.
     *
     * @return the clock
     */
    public Clock getClock() {
        return clock;
    }

    /**
     * Builds {@link WebhookOptions}.
     */
    public static final class Builder {
        private Duration tolerance = DEFAULT_TOLERANCE;
        private Clock clock = Clock.systemUTC();

        private Builder() {
        }

        /**
         * How far the timestamp may be from now; default five minutes.
         *
         * @param tolerance the tolerance
         * @return this builder
         */
        public Builder tolerance(Duration tolerance) {
            this.tolerance = Objects.requireNonNull(tolerance, "tolerance");
            return this;
        }

        /**
         * The clock that gives now (for tests); default the system clock.
         *
         * @param clock the clock
         * @return this builder
         */
        public Builder clock(Clock clock) {
            this.clock = Objects.requireNonNull(clock, "clock");
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the options
         */
        public WebhookOptions build() {
            return new WebhookOptions(this);
        }
    }
}
