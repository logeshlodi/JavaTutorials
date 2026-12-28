package io.github.logeshlodi.javacore.lesson32_lowleveldesign;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;
import java.util.List;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.LruCacheExample.LruCache;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.ParkingLotExample.ParkingLot;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.ParkingLotExample.Spot;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.ParkingLotExample.Ticket;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.ParkingLotExample.VehicleType;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.RateLimiterExample.FakeClock;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.RateLimiterExample.TokenBucket;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.VendingMachineExample.Machine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * The use cases a tester lists in a low-level design round, written as tests. In an interview, naming these is
 * half the answer: the happy path, the boundaries, the full and empty cases, and the misuse.
 */
@DisplayName("Lesson 32: low-level design use cases")
class LowLevelDesignTest {

    @Nested
    @DisplayName("parking lot")
    class ParkingLotCases {

        @Test
        void aBikeTakesTheSmallestSpotFirst() {
            assertThat(ParkingLotExample.smallLot().enter("B", VehicleType.BIKE)).get()
                    .extracting(ticket -> ticket.spot().id()).isEqualTo("B1");
        }

        @Test
        void aTruckDoesNotFitInACarSpot() {
            ParkingLot lot = new ParkingLot(List.of(new Spot("C1", VehicleType.CAR)), ParkingLotExample.HOURLY);
            assertThat(lot.enter("T", VehicleType.TRUCK)).isEmpty();
        }

        @Test
        void aFullLotRefusesEntry() {
            ParkingLot lot = new ParkingLot(List.of(new Spot("C1", VehicleType.CAR)), ParkingLotExample.HOURLY);
            lot.enter("A", VehicleType.CAR);
            assertThat(lot.enter("B", VehicleType.CAR)).isEmpty();
            assertThat(lot.freeSpots()).isZero();
        }

        @ParameterizedTest(name = "{0} for {1} minutes costs {2}")
        @CsvSource({"CAR, 1, 30", "CAR, 60, 30", "CAR, 61, 60", "BIKE, 180, 30", "TRUCK, 0, 60"})
        void theFeeRoundsUpToTheStartedHour(VehicleType type, int minutes, int fee) {
            assertThat(ParkingLotExample.HOURLY.fee(type, Duration.ofMinutes(minutes))).isEqualTo(fee);
        }

        @Test
        void aTicketCannotBeUsedTwice() {
            ParkingLot lot = ParkingLotExample.smallLot();
            Ticket ticket = lot.enter("A", VehicleType.CAR).orElseThrow();
            lot.exit(ticket, VehicleType.CAR, Duration.ofMinutes(30));
            assertThatThrownBy(() -> lot.exit(ticket, VehicleType.CAR, Duration.ofMinutes(30)))
                    .isInstanceOf(IllegalStateException.class).hasMessageContaining("not in use");
        }
    }

    @Nested
    @DisplayName("vending machine")
    class VendingMachineCases {

        @Test
        void exactMoneyGivesNoChange() {
            Machine machine = new Machine().add("tea", 20, 1);
            machine.insert(20);
            assertThat(machine.select("tea")).isEqualTo("here is your tea, change 0");
        }

        @Test
        void anUnknownProductKeepsTheMoney() {
            Machine machine = new Machine().add("tea", 20, 1);
            machine.insert(20);
            assertThat(machine.select("juice")).isEqualTo("unknown product juice");
            assertThat(machine.cancel()).isEqualTo("refunded 20");
        }

        @Test
        void cancelInIdleRefundsNothing() {
            assertThat(new Machine().cancel()).isEqualTo("nothing to refund");
        }
    }

    @Nested
    @DisplayName("LRU cache")
    class LruCacheCases {

        @Test
        void updatingAnEntryDoesNotGrowTheCache() {
            LruCache<String, Integer> cache = new LruCache<>(2);
            cache.put("a", 1);
            cache.put("a", 2);
            cache.put("b", 3);
            assertThat(cache).containsExactly(java.util.Map.entry("a", 2), java.util.Map.entry("b", 3));
        }

        @Test
        void theLeastRecentlyUsedEntryGoesFirst() {
            LruCache<String, Integer> cache = new LruCache<>(2);
            cache.put("a", 1);
            cache.put("b", 2);
            cache.get("a");
            cache.put("c", 3);
            assertThat(cache.keySet()).containsExactly("a", "c");
        }
    }

    @Nested
    @DisplayName("rate limiter")
    class RateLimiterCases {

        @Test
        void aBurstUpToTheCapacityPassesThenRequestsAreRefused() {
            TokenBucket bucket = new TokenBucket(5, 1, new FakeClock());
            for (int i = 0; i < 5; i++) {
                assertThat(bucket.tryAcquire()).as("request %d", i + 1).isTrue();
            }
            assertThat(bucket.tryAcquire()).isFalse();
        }

        @Test
        void tokensNeverPileUpAboveTheCapacity() {
            FakeClock clock = new FakeClock();
            TokenBucket bucket = new TokenBucket(2, 1, clock);
            clock.advanceMillis(60_000); // a quiet minute
            assertThat(bucket.tryAcquire()).isTrue();
            assertThat(bucket.tryAcquire()).isTrue();
            assertThat(bucket.tryAcquire()).isFalse();
        }

        @Test
        void halfASecondGivesHalfAToken() {
            FakeClock clock = new FakeClock();
            TokenBucket bucket = new TokenBucket(1, 1, clock);
            bucket.tryAcquire();
            clock.advanceMillis(500);
            assertThat(bucket.tryAcquire()).isFalse();
            clock.advanceMillis(500);
            assertThat(bucket.tryAcquire()).isTrue();
        }
    }
}
