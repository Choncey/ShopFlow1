package com.etiya.LogerLogic;

import com.etiya.Loggerr.Logger;

public class LogEnricher extends Logger {
    protected Logger next;

    public LogEnricher(Logger next) {
        this.next = next;
    }

    @Override
    public void log(String level, String message) {
        next.log(level, message);
    }

    public void log(LogRecord record) {
        next.log(record.level, record.message);
    }
}

