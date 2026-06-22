package com.etiya.LogerLogic;

import com.etiya.Loggerr.Logger;

import java.util.ArrayList;
import java.util.List;

public class CompositeLogger extends Logger {
    private List<Logger> loggers = new ArrayList<>();

    public CompositeLogger(Logger... loggerArray) {
        for (Logger l : loggerArray) {
            loggers.add(l);
        }
    }

    @Override
    public void log(String level, String message) {
        for (Logger l : loggers) {
            l.log(level, message);
        }
    }
}

