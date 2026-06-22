package com.etiya.Loggerr;

public class DatabaseLogger extends Logger {
    @Override
    public void log(String level, String message) {
        System.out.println("[DB] " + level + ": " + message);
    }
}
