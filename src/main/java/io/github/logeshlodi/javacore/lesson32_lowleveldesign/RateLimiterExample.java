package io.github.logeshlodi.javacore.lesson32_lowleveldesign;

import java.util.function.LongSupplier;

/**
 * Lesson 32.4: design a rate limiter with a token bucket.
 *
 * <p>The bucket holds up to {@code capacity} tokens and gains {@code refillPerSecond} tokens a second. A request
 * takes one token or is refused (HTTP 429 "Too Many Requests"). Bursts up to the capacity are allowed, the
 * average rate is limited. The clock is passed in, so a test can move time forward without sleeping: testable
 * design is part of the answer. Use cases to test: a burst up to the capacity, the next request refused, tokens
 * back after time passes, never more than the capacity.
 */
public class RateLimiterExample {

    static final class TokenBucket {
        private final int capacity;
        private final double refillPerSecond;
        private final LongSupplier nanoClock;
        private double tokens;
        private long last;

        TokenBucket(int capacity, double refillPerSecond, LongSupplier nanoClock) {
            this.capacity = capacity;
            this.refillPerSecond = refillPerSecond;
            this.nanoClock = nanoClock;
            this.tokens = capacity;
            this.last = nanoClock.getAsLong();
        }

        synchronized boolean tryAcquire() {
            long now = nanoClock.getAsLong();
            tokens = Math.min(capacity, tokens + (now - last) / 1_000_000_000.0 * refillPerSecond);
            last = now;
            if (tokens >= 1) {
                tokens -= 1;
                return true;
            }
            return false;
        }
    }

    /** A clock a test can move. */
    static final class FakeClock implements LongSupplier {
        private long nanos;

        void advanceMillis(long millis) {
            nanos += millis * 1_000_000;
        }

        @Override
        public long getAsLong() {
            return nanos;
        }
    }

    public static void main(String[] args) {
        FakeClock clock = new FakeClock();
        TokenBucket bucket = new TokenBucket(3, 1, clock);
        StringBuilder answers = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            answers.append(bucket.tryAcquire() ? "200 " : "429 ");
        }
        clock.advanceMillis(1000);
        answers.append(bucket.tryAcquire() ? "200" : "429");
        System.out.println("burst of 4, then one after a second: " + answers);
    }
}
