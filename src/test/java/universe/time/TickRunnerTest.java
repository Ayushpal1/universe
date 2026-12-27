package universe.time;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TickRunnerTest {
    @Test void rejectsMissingInputs() {
        assertThrows(NullPointerException.class, () -> new TickRunner(null, c -> {}));
        assertThrows(NullPointerException.class, () -> new TickRunner(SimulationClock.start(), null));
    }

    @Test void failedHandlerLeavesClockAtLastSuccessfulTick() {
        var runner = new TickRunner(SimulationClock.start(), c -> {
            if (c.tick() == 2) throw new IllegalStateException("Simulated failure");
        });
        runner.step();
        assertThrows(IllegalStateException.class, runner::step);
        assertEquals(new SimulationClock(5, 1), runner.clock());
    }
}
