package universe.time;

/** Immutable logical time at a tick boundary. Tick zero is midnight on day zero. */
public record SimulationClock(int secondsPerTick, long tick) {
    private static final long DAY_SECONDS = 86_400L;

    public SimulationClock {
        if (secondsPerTick <= 0 || tick < 0) {
            throw new IllegalArgumentException("Expected a positive tick duration and nonnegative tick");
        }
        Math.multiplyExact(tick, secondsPerTick);
    }

    public static SimulationClock start() {
        return new SimulationClock(5, 0);
    }

    public SimulationClock next() {
        return new SimulationClock(secondsPerTick, Math.incrementExact(tick));
    }

    public long elapsedSeconds() {
        return tick * secondsPerTick;
    }

    public long completedDays() {
        return elapsedSeconds() / DAY_SECONDS;
    }

    public long secondOfDay() {
        return elapsedSeconds() % DAY_SECONDS;
    }
}
