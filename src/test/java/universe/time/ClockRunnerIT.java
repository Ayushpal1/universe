package universe.time;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClockRunnerIT {
    @Test void fullDayDeliversEveryTickOnceAndInOrder() {
        var observed = new ArrayList<Long>();
        var runner = new TickRunner(SimulationClock.start(), c -> observed.add(c.tick()));
        for (int i = 0; i < 17_280; i++) runner.step();
        assertEquals(17_280, observed.size());
        for (int i = 0; i < observed.size(); i++) assertEquals(i + 1L, observed.get(i));
        assertEquals(1, runner.clock().completedDays());
        assertEquals(0, runner.clock().secondOfDay());
    }

    @Test void rebuildingRunnerAtMidnightBoundaryMatchesUninterruptedRun() {
        var full = new ArrayList<Long>();
        var split = new ArrayList<Long>();
        var initial = new SimulationClock(7, 12_341);
        var uninterrupted = new TickRunner(initial, c -> full.add(c.elapsedSeconds()));
        for (int i = 0; i < 3; i++) uninterrupted.step();
        var first = new TickRunner(initial, c -> split.add(c.elapsedSeconds()));
        first.step();
        var resumed = new TickRunner(first.clock(), c -> split.add(c.elapsedSeconds()));
        resumed.step();
        resumed.step();
        assertEquals(full, split);
        assertEquals(uninterrupted.clock(), resumed.clock());
        assertEquals(12_342, first.clock().tick());
    }
}
