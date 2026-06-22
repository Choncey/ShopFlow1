package com.etiya.Loggerr;

public class FileLogger extends Logger {
    @Override
    public void log(String level, String message) {
        System.out.println("[FILE] " + level + ": " + message);
    }
}
