package io.github.logeshlodi.javacore.lesson02_controlflow;

/**
 * Lesson 2.3: switch, from the classic statement to the modern expression.
 *
 * <ul>
 *   <li>Classic {@code case X:} falls through to the next case unless you write {@code break}. Forgetting
 *       {@code break} is a well-known bug.</li>
 *   <li>Arrow cases {@code case X ->} (Java 14+) never fall through, can list several labels, and the switch can
 *       give back a value. {@code yield} returns a value from a block.</li>
 *   <li>A switch over an enum or sealed type can be exhaustive: the compiler checks every value is handled.</li>
 *   <li>Lesson 23 shows pattern matching in switch.</li>
 * </ul>
 */
public class SwitchExample {

    enum Day { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }

    static String classicSwitch(int month) {
        String season;
        switch (month) {
            case 12:
            case 1:
            case 2:
                season = "Winter";
                break;
            case 3:
            case 4:
            case 5:
                season = "Summer";
                break;
            default:
                season = "Monsoon or autumn";
                break;
        }
        return season;
    }

    static String dayType(Day day) {
        return switch (day) {
            case SATURDAY, SUNDAY -> "Weekend";
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> "Weekday";
        };
    }

    static int workingHours(Day day) {
        return switch (day) {
            case SATURDAY -> 4;
            case SUNDAY -> 0;
            default -> {
                int base = 8;
                yield day == Day.FRIDAY ? base - 2 : base;
            }
        };
    }

    public static void main(String[] args) {
        System.out.println("Month 1: " + classicSwitch(1));
        System.out.println("Month 4: " + classicSwitch(4));
        System.out.println("Month 8: " + classicSwitch(8));
        for (Day day : Day.values()) {
            System.out.println(day + " is a " + dayType(day) + ", hours: " + workingHours(day));
        }

        String command = "stop";
        switch (command) { // switch works on String too
            case "start" -> System.out.println("Starting");
            case "stop" -> System.out.println("Stopping");
            default -> System.out.println("Unknown command");
        }
    }
}
