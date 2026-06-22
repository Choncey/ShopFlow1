package com.etiya.LogerLogic;

import com.etiya.Loggerr.Logger;

public class FilteredLogger extends Logger {
    private Logger wrapped;
    private int minLevel;

    public static final int DEBUG = 0;
    public static final int INFO  = 1;
    public static final int WARN  = 2;
    public static final int ERROR = 3;

    public FilteredLogger(Logger wrapped, int minLevel) {
        this.wrapped  = wrapped;
        this.minLevel = minLevel;
    }

    @Override
    public void log(String level, String message) {
        if (toInt(level) >= minLevel) {
            wrapped.log(level, message);
        }
    }

    private int toInt(String level) {
        switch (level) {
            case "DEBUG": return DEBUG;
            case "INFO":  return INFO;
            case "WARN":  return WARN;
            case "ERROR": return ERROR;
            default:      return DEBUG;
        }
    }
}

