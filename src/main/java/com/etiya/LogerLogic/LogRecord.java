package com.etiya.LogerLogic;

public class LogRecord {
    public String level;
    public String message;
    public String timestamp;
    public String className;
    public String threadName;
    public String correlationId;

    public LogRecord(String level, String message) {
        this.level   = level;
        this.message = message;
    }

    public LogRecord withTimestamp(String ts) {
        LogRecord r = copy();
        r.timestamp = ts;
        return r;
    }
    public LogRecord withCorrelationId(String id) {
        LogRecord r = copy();
        r.correlationId = id;
        return r;
    }
    public LogRecord withMessage(String msg) {
        LogRecord r = copy();
        r.message = msg;
        return r;
    }

    private LogRecord copy() {
        LogRecord r = new LogRecord(level, message);
        r.timestamp     = this.timestamp;
        r.className     = this.className;
        r.threadName    = this.threadName;
        r.correlationId = this.correlationId;
        return r;
    }
}
