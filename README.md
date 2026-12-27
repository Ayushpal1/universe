# Universe — iteration 01

Use a full JDK 21 and Maven 3.9+. Open the folder containing pom.xml. Run `mvn test` for unit tests or `mvn verify` for both unit and integration tests. Maven needs access to Central on first use.

SimulationClock.start() begins at day zero, midnight. For a custom interval use new SimulationClock(secondsPerTick, 0). This iteration supports positive whole seconds and 24-hour days. TickRunner.step() calls a synchronous handler with the next timestamp. Call it from one thread and do not call step recursively. A failed handler leaves the clock unchanged. The handler is responsible for its own side effects.

The integration tests exercise a complete simulated day and an in-memory restart. No disk recovery, CPU scheduling, animation or wall-clock pacing yet. TESTS.txt records the JUnit Platform 1.11.4 run using the Java 21 compiler directly. Maven plugin resolution was unavailable in the build environment.

Next increment proposed: a pacing policy using a controllable time source, with tests for normal speed, acceleration and slow workers.
