package com.etiya.Enrichers;

import com.etiya.LogerLogic.LogEnricher;
import com.etiya.LogerLogic.LogRecord;
import com.etiya.Loggerr.Logger;

public class MaskingEnricher extends LogEnricher {

    public MaskingEnricher(Logger next) {
        super(next);
    }

    @Override
    public void log(String level, String message) {
        String masked = mask(message);
        if (next instanceof LogEnricher) {
            LogRecord record = new LogRecord(level, masked);
            ((LogEnricher) next).log(record);
        } else {
            next.log(level, masked);
        }
    }

    private String mask(String message) {
        return message
                .replaceAll("\\b\\d{16}\\b", "****")
                .replaceAll("(?i)(password|pwd)=[^\\s&]+", "password=****");
    }
}
