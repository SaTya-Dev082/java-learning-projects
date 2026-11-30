package com.datajpa.learning.modern;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

public final class ExpiryService {
    private final Clock clock;

    public ExpiryService(Clock clock) {
        this.clock = Objects.requireNonNull(clock);
    }

    public Instant expiresAfter(Duration duration) {
        if (duration.isNegative() || duration.isZero()) {
            throw new IllegalArgumentException("Expiry duration must be positive.");
        }
        return Instant.now(clock).plus(duration);
    }

    public boolean isExpired(Instant expiresAt) {
        return !Instant.now(clock).isBefore(expiresAt); // Equality counts as expired.
    }
}
