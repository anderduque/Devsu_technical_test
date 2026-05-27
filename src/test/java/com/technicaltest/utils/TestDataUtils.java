package com.technicaltest.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TestDataUtils {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private TestDataUtils() {
    }

    public static String uniqueReference(String prefix) {
        return prefix + "-" + LocalDateTime.now().format(FORMATTER);
    }
}
