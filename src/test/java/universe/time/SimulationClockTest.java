package universe.time;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class SimulationClockTest {
    @Test void defaultsToFiveSecondsAndStartsAtMidnight() {
        assertEquals(new SimulationClock(5, 0), SimulationClock.start());
    }

    @Test void advancingPreservesThePreviousState() {
        var initial = new SimulationClock(7, 12);
        assertEquals(new SimulationClock(7, 13), initial.next());
        assertEquals(84, initial.elapsedSeconds());
    }

    @ParameterizedTest
    @CsvSource({"5,17279,0,86395", "5,17280,1,0", "7,12343,1,1",
                "5,630720000,36500,0", "5,6307200000,365000,0"})
    void dayBoundariesAndLongRuns(int duration, long tick, long days, long seconds) {
        var clock = new SimulationClock(duration, tick);
        assertEquals(days, clock.completedDays());
        assertEquals(seconds, clock.secondOfDay());
    }

    @ParameterizedTest
    @CsvSource({"0,0", "-1,0", "5,-1"})
    void rejectsInvalidConfiguration(int duration, long tick) {
        assertThrows(IllegalArgumentException.class, () -> new SimulationClock(duration, tick));
    }

    @Test void elapsedSecondsCannotWrap() {
        assertThrows(ArithmeticException.class, () -> new SimulationClock(2, Long.MAX_VALUE));
    }

    @Test void tickCannotWrap() {
        var last = new SimulationClock(1, Long.MAX_VALUE);
        assertThrows(ArithmeticException.class, last::next);
    }
}
