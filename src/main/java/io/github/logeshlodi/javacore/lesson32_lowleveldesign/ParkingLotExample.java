package io.github.logeshlodi.javacore.lesson32_lowleveldesign;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Lesson 32.1: design a parking lot.
 *
 * <ol>
 *   <li><b>Requirements:</b> bikes, cars and trucks; spots of three sizes; a vehicle may use a spot of its size or
 *       bigger; a ticket on entry; a fee on exit by the hour, rounded up; a full lot refuses entry.</li>
 *   <li><b>Entities:</b> {@code VehicleType}, {@code Spot}, {@code Ticket}, {@code ParkingLot}, {@code FeePolicy}.</li>
 *   <li><b>Patterns:</b> an enum that knows which spots fit; a {@code FeePolicy} strategy, so weekend prices do not
 *       change the lot.</li>
 *   <li><b>Use cases to test:</b> smallest fitting spot first, a car takes a truck spot when cars are full, a full
 *       lot, the fee rounds up, a ticket cannot be used twice.</li>
 * </ol>
 */
public class ParkingLotExample {

    enum VehicleType {
        BIKE, CAR, TRUCK;

        /** A vehicle fits its own size or any bigger one. */
        boolean fitsIn(VehicleType spotSize) {
            return spotSize.ordinal() >= ordinal();
        }
    }

    record Spot(String id, VehicleType size) {
    }

    record Ticket(int number, String plate, Spot spot) {
    }

    interface FeePolicy {
        int fee(VehicleType type, Duration parked);
    }

    /** Rupees per started hour: 10 for a bike, 30 for a car, 60 for a truck. */
    static final FeePolicy HOURLY = (type, parked) -> {
        long hours = Math.max(1, (parked.toMinutes() + 59) / 60);
        int rate = switch (type) {
            case BIKE -> 10;
            case CAR -> 30;
            case TRUCK -> 60;
        };
        return (int) hours * rate;
    };

    static class ParkingLot {
        private final List<Spot> spots;
        private final Map<Spot, Ticket> taken = new HashMap<>();
        private final FeePolicy fees;
        private int nextTicket = 1;

        ParkingLot(List<Spot> spots, FeePolicy fees) {
            // Smallest spots first, so a bike does not take a truck spot while bike spots are free.
            this.spots = new ArrayList<>(spots);
            this.spots.sort(java.util.Comparator.comparing(Spot::size));
            this.fees = fees;
        }

        Optional<Ticket> enter(String plate, VehicleType type) {
            return spots.stream()
                    .filter(spot -> !taken.containsKey(spot) && type.fitsIn(spot.size()))
                    .findFirst()
                    .map(spot -> {
                        Ticket ticket = new Ticket(nextTicket++, plate, spot);
                        taken.put(spot, ticket);
                        return ticket;
                    });
        }

        int exit(Ticket ticket, VehicleType type, Duration parked) {
            if (!ticket.equals(taken.get(ticket.spot()))) {
                throw new IllegalStateException("Ticket " + ticket.number() + " is not in use");
            }
            taken.remove(ticket.spot());
            return fees.fee(type, parked);
        }

        int freeSpots() {
            return spots.size() - taken.size();
        }
    }

    static ParkingLot smallLot() {
        return new ParkingLot(List.of(
                new Spot("B1", VehicleType.BIKE), new Spot("C1", VehicleType.CAR),
                new Spot("C2", VehicleType.CAR), new Spot("T1", VehicleType.TRUCK)), HOURLY);
    }

    public static void main(String[] args) {
        ParkingLot lot = smallLot();
        Ticket bike = lot.enter("TN01AB1234", VehicleType.BIKE).orElseThrow();
        Ticket car1 = lot.enter("TN02CD5678", VehicleType.CAR).orElseThrow();
        lot.enter("TN03EF9012", VehicleType.CAR).orElseThrow();
        Ticket car3 = lot.enter("TN04GH3456", VehicleType.CAR).orElseThrow();
        System.out.println("bike parked in " + bike.spot().id() + ", third car in " + car3.spot().id());
        System.out.println("a truck now: " + lot.enter("TN05IJ7890", VehicleType.TRUCK).map(Ticket::number).orElse(-1));

        System.out.println("car fee for 2h10m: " + lot.exit(car1, VehicleType.CAR, Duration.ofMinutes(130)));
        System.out.println("free spots: " + lot.freeSpots());
    }
}
