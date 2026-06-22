package com.etiya.LogerLogic;

import com.etiya.Loggerr.Logger;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncLogger extends Logger {
    private Logger wrapped;
    private ExecutorService executor = Executors.newCachedThreadPool();

    public AsyncLogger(Logger wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void log(String level, String message) {
        executor.submit(() -> {
            try {
                wrapped.log(level, message);
            } catch (Exception e) {
                System.err.println("[ASYNC] Log başarısız: " + e.getMessage());
            }
        });
    }
}
