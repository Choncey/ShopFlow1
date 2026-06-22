package com.etiya.Service;

import com.etiya.LogerLogic.LoggerFactory;
import com.etiya.Loggerr.Logger;

public class ProductService {
    private Logger logger = LoggerFactory.getLogger("ProductService");

    public void list() {
        logger.log("INFO", "Ürün listesi getirildi");
    }
}
