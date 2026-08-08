package io.aisoc.common.util;

import java.time.Instant;

public final class DateUtils {

    private DateUtils() {
    }

    public static Instant nowUtc() {
        return Instant.now();
    }

}