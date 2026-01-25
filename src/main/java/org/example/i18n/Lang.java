// src/main/java/org/example/i18n/Lang.java
package org.example.i18n;

import java.util.Map;

public class Lang {

    public static String current = "mn"; // "mn" = Mongolian, "en" = English

    private static final Map<String, Map<String, String>> texts = Map.of(
            "mn", Map.of(
                    "pleaseChooseProduct", "Бараагаа сонгоно уу.",
                    "food", "ХООЛ",
                    "drinks", "УНДАА",
                    "services", "ҮЙЛЧИЛГЭЭ",
                    "information", "МЭДЭЭЛЭЛ",
                    "back", "Буцах",
                    "thank_you", "БАЯРЛАЛАА!",  
                    "pay", "ТӨЛӨХ", 
                    "empty_cart", "Сагс хоосон байна"
            ),
            "en", Map.of(
                    "pleaseChooseProduct", "Please choose your product.",
                    "food", "Food",
                    "drinks", "Drinks",
                    "services", "Services",
                    "information", "Information",
                    "back", "Back",
                    "thank_you", "Thank You!",
                    "pay", "Pay",   
                    "empty_cart", "Cart is empty"
            )
    );

    // Use like: Lang.get("welcome_title")
    public static String get(String key) {
        return texts.get(current).getOrDefault(key, key);
    }

    public static void set(String languageCode) {
        current = languageCode;
    }
}