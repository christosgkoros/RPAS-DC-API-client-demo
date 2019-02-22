package org.cgoro.rpas.dc.demo.simulation.common;

import java.time.Instant;
import java.util.concurrent.TimeUnit;

public class Util {

    public static long getMicroTimestamp() {
        Instant inst = Instant.now();
        return TimeUnit.SECONDS.toMicros(inst.getEpochSecond()) + TimeUnit.NANOSECONDS.toMicros(inst.getNano());
    }
}
