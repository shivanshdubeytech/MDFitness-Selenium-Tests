package com.mdfitness.config;

/**
 * Shared configuration for the MD Fitness Selenium + TestNG suite.
 * Override with: mvn test -DbaseUrl=http://localhost:3000 -Dheadless=true
 */
public final class TestConfig {

    private static final String DEFAULT_BASE_URL = "https://mdfitness-gym.netlify.app";

    public static final int EXPLICIT_WAIT_SECONDS = 15;
    public static final int IMPLICIT_WAIT_SECONDS = 5;
    public static final int PAGE_LOAD_TIMEOUT_SECONDS = 60;

    private TestConfig() {
    }

    public static String getBaseUrl() {
        String url = System.getProperty("baseUrl");
        return (url == null || url.isBlank()) ? DEFAULT_BASE_URL : url.trim();
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless"));
    }
}
