package io.github.logeshlodi.javacore.lesson00_cricket;

/**
 * Thrown when a ball breaks a rule of cricket or of the score file: seven runs off the bat, a seventh ball in an
 * over, a ball bowled to the batter who is not on strike.
 *
 * <p>It extends {@link RuntimeException}, so it is <b>unchecked</b>: the compiler does not force every caller to
 * catch it. That suits a mistake in the data, which the caller usually cannot fix. It has to be unchecked here
 * anyway, because a record's constructor ({@link Ball}) is not allowed a {@code throws} clause.
 */
public class InvalidBallException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidBallException(String message) {
        super(message);
    }

    public InvalidBallException(String message, Throwable cause) {
        super(message, cause);
    }
}
