package com.etiya.Enrichers;

// TimestampEnricher.java
import com.etiya.LogerLogic.LogEnricher;
import com.etiya.LogerLogic.LogRecord;
import com.etiya.Loggerr.Logger;

import java.time.LocalDateTime;

public class TimestampEnricher extends LogEnricher {

    public TimestampEnricher(Logger next) {
        super(next);
    }

    @Override
    public void log(String level, String message) {
        LogRecord record = new LogRecord(level, message);
        record.timestamp  = LocalDateTime.now().toString();
        record.threadName = Thread.currentThread().getName();
        if (next instanceof LogEnricher) {
            ((LogEnricher) next).log(record);
        } else {
            next.log(level, "[" + record.timestamp + "] " + message);
        }
    }
}
