package io.github.logeshlodi.javacore.lesson00_cricket;

import java.util.List;

/**
 * The two made-up teams used in every worked example of these learning repositories.
 *
 * <p>{@code List.of(...)} makes an <b>immutable</b> list: nobody can add, remove or reorder a player by mistake.
 * The order matters: it is the batting order.
 */
public final class Squads {

    public static final String CHENNAI = "Chennai Chargers";
    public static final String MUMBAI = "Mumbai Mavericks";

    /** Chennai Chargers' top five, in batting order. */
    public static final List<Player> CHENNAI_CHARGERS = List.of(
            new Player("Arjun Mehta", CHENNAI),
            new Player("Dev Sharma", CHENNAI),
            new Player("Nikhil Joshi", CHENNAI),
            new Player("Rohan Iyer", CHENNAI),
            new Player("Kabir Nair", CHENNAI));

    /** Mumbai Mavericks' five bowlers. */
    public static final List<Player> MUMBAI_MAVERICKS = List.of(
            new Player("Imran Khan", MUMBAI),
            new Player("Suresh Desai", MUMBAI),
            new Player("Sanjay Pillai", MUMBAI),
            new Player("Aditya Rao", MUMBAI),
            new Player("Manoj Kulkarni", MUMBAI));

    private Squads() {
    }
}
