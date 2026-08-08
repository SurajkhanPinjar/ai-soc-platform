package io.aisoc.common.util;

import java.util.UUID;

public final class LogUtils {

    private LogUtils() {
    }

    public static UUID newEventId() {
        return UUID.randomUUID();
    }

}