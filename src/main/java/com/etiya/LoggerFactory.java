package com.etiya;

import java.util.HashMap;
import java.util.Map;

public class LoggerFactory {
    private static Map<String, Logger> config = new HashMap<>();
    static {
        config.put("ProductService",
                new FilteredLogger(new FileLogger(), FilteredLogger.DEBUG)
        );

        config.put("PaymentService",
                new CompositeLogger(
                        new FilteredLogger(new DatabaseLogger(), FilteredLogger.WARN),
                        new FilteredLogger(new FileLogger(),     FilteredLogger.DEBUG),
                        new FilteredLogger(new EmailLogger(),    FilteredLogger.ERROR)
                )
        );
    }
    public static Logger getLogger(String serviceName) {
        Logger logger = config.get(serviceName);
        if (logger == null) {
            return new Logger();
        }
        return logger;
    }
}
