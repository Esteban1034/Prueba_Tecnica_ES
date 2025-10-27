package com.esteban.prueba_tecnica.util;

public class PanUtils {

    public static String maskPan(String pan) {
        if (pan == null || pan.length() < 10) {
            return "****";
        }
        String first6 = pan.substring(0, 6);
        String last4 = pan.substring(pan.length() - 4);
        String masked = first6 + "******" + last4;
        return masked;
    }
}
