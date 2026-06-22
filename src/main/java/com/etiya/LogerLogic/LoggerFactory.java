package com.etiya.LogerLogic;

import com.etiya.Loggerr.*;
import com.etiya.Enrichers.MaskingEnricher;
import com.etiya.Enrichers.TimestampEnricher;

import java.util.HashMap;
import java.util.Map;

public class LoggerFactory {
    private static Map<String, Logger> config = new HashMap<>();

    static {
        config.put("ProductService",
                new FilteredLogger(new SlackLogger(), FilteredLogger.DEBUG)
        );
        config.put("PaymentService",
                new MaskingEnricher(
                        new TimestampEnricher(
                                new CompositeLogger(
                                        // DB down → dosyaya düş
                                        new FallbackLogger(
                                                new FilteredLogger(new DatabaseLogger(), FilteredLogger.WARN),
                                                new FileLogger()
                                        ),
                                        // Email yavaş → async gönder
                                        new AsyncLogger(
                                                new FilteredLogger(new EmailLogger(), FilteredLogger.ERROR)
                                        )
                                )
                        )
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
