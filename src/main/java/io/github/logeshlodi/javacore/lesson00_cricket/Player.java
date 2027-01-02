package io.github.logeshlodi.javacore.lesson00_cricket;

/**
 * One cricketer and the team they play for.
 *
 * <p>A {@code record} is a class that only carries data. This one line gives a constructor, the methods
 * {@code name()} and {@code team()}, and a correct {@code equals}, {@code hashCode} and {@code toString}. The
 * compact constructor below refuses a player with no name, so a bad {@code Player} can never exist.
 */
public record Player(String name, String team) {

    public Player {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("A player needs a name");
        }
        if (team == null || team.isBlank()) {
            throw new IllegalArgumentException(name + " needs a team");
        }
    }
}
