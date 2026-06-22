package com.etiya;

import java.util.List;

public class ProductService {
    private Logger logger = LoggerFactory.getLogger("ProductService");

    public void list() {
        logger.log("INFO", "Ürün listesi getirildi");
    }
}
