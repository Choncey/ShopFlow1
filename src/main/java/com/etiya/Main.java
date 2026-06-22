package com.etiya;

import com.etiya.LogerLogic.LoggerFactory;
import com.etiya.Loggerr.Logger;

public class Main {

    public static void main(String[] args) {

        // ════════════════════════════════════════════════════════
        // TEST 1 — PaymentService: kart numarası maskelenmeli
        // Beklenti: "4532015112830366" → "****" görünmeli
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 1: Kart Numarası Maskeleme ===");
        Logger paymentLogger = LoggerFactory.getLogger("PaymentService");
        paymentLogger.log("ERROR", "Odeme basarisiz. Kart: 4532015112830366");

        System.out.println();

        System.out.println("wef3WGW4G4WGW4");
        Logger productTLogger = LoggerFactory.getLogger("ProductService");
        productTLogger.log("ERROR","mesaj");

        // ════════════════════════════════════════════════════════
        // TEST 2 — PaymentService: şifre maskelenmeli
        // Beklenti: "pwd=gizli123" → "password=****" görünmeli
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 2: Sifre Maskeleme ===");
        paymentLogger.log("ERROR", "Giris denemesi. pwd=gizli123 kullanici=ali");

        System.out.println();

        // ════════════════════════════════════════════════════════
        // TEST 3 — PaymentService INFO: EmailLogger'a GİTMEMELİ
        // EmailLogger sadece ERROR alır
        // Beklenti: Email çıktısı görünmemeli
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 3: INFO seviyesi — Email'e gitmemeli ===");
        paymentLogger.log("INFO", "Odeme akisi basladi");

        System.out.println();

        // ════════════════════════════════════════════════════════
        // TEST 4 — PaymentService WARN: DB'ye gitmeli, Email'e GİTMEMELİ
        // DatabaseLogger WARN ve üstünü alır
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 4: WARN seviyesi — DB'ye gitmeli, Email'e gitmemeli ===");
        paymentLogger.log("WARN", "Gecikli odeme tespit edildi");

        System.out.println();

        // ════════════════════════════════════════════════════════
        // TEST 5 — ProductService: sadece FileLogger'a gitmeli
        // Beklenti: DB ve Email çıktısı görünmemeli
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 5: ProductService — Sadece File ===");
        Logger productLogger = LoggerFactory.getLogger("ProductService");
        productLogger.log("INFO", "Urun listesi getirildi. Toplam: 42 urun");

        System.out.println();

        // ════════════════════════════════════════════════════════
        // TEST 6 — Timestamp otomatik eklendi mi?
        // Beklenti: çıktıda "2025-06-22T..." formatı görünmeli
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 6: Timestamp kontrol ===");
        paymentLogger.log("ERROR", "Timestamp test mesaji");

        System.out.println();

        // ════════════════════════════════════════════════════════
        // TEST 7 — Maskeleme + Timestamp aynı anda
        // Beklenti: hem **** hem timestamp görünmeli
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 7: Maskeleme + Timestamp birlikte ===");
        paymentLogger.log("ERROR", "Islem hatasi. Kart: 9999888877776666 pwd=test99");

        System.out.println();

        // ════════════════════════════════════════════════════════
        // TEST 8 — Tanımsız servis: çökmemeli
        // LoggerFactory null yerine base Logger dönüyor
        // Beklenti: hata fırlatmadan sessizce geçmeli
        // ════════════════════════════════════════════════════════
        System.out.println("=== TEST 8: Tanimsiz servis — cokme olmamali ===");
        Logger unknownLogger = LoggerFactory.getLogger("BilinmeyenServis");
        unknownLogger.log("INFO", "Bu log bir yere gitmeyecek ama patlamayacak");

        System.out.println();
        System.out.println("=== Tum testler tamamlandi ===");
    }

}
