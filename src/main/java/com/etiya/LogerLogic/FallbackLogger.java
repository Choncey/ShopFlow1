package com.etiya.LogerLogic;

import com.etiya.Loggerr.Logger;

public class FallbackLogger extends Logger {
    private Logger primary;
    private Logger fallback;

    public FallbackLogger(Logger primary, Logger fallback) {
        this.primary  = primary;
        this.fallback = fallback;
    }

    @Override
    public void log(String level, String message) {
        try {
            primary.log(level, message);
        } catch (Exception e) {
            System.err.println("[FALLBACK] Primary failed, falling back: " + e.getMessage());
            try {
                fallback.log(level, message);
            } catch (Exception e2) {
                System.err.println("[FALLBACK] Fallback also failed.");
            }
        }
    }
}
