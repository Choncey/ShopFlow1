package com.etiya;

public class EmailLogger extends Logger {
    @Override
    public void log(String level, String message) {
        System.out.println("[EMAIL] " + level + ": " + message);
    }
}
