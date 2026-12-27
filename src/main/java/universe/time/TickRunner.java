package universe.time;

import java.util.Objects;
import java.util.function.Consumer;

/** Single-threaded. The caller decides how often to step the simulation. */
public final class TickRunner {
    private SimulationClock clock;
    private final Consumer<SimulationClock> onTick;

    public TickRunner(SimulationClock initial, Consumer<SimulationClock> onTick) {
        clock = Objects.requireNonNull(initial);
        this.onTick = Objects.requireNonNull(onTick);
    }

    public SimulationClock clock() {
        return clock;
    }

    /** Advance only after the handler succeeds. The handler owns its own side effects. */
    public void step() {
        SimulationClock candidate = clock.next();
        onTick.accept(candidate);
        clock = candidate;
    }
}
