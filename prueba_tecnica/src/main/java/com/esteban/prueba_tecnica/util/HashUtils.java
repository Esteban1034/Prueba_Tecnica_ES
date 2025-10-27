package com.esteban.prueba_tecnica.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;

public class HashUtils {

    public static String hashPanAndDate(String pan) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String toHash = pan + LocalDate.now();
            byte[] encodedHash = digest.digest(toHash.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : encodedHash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.substring(0, 32); // recortamos a 32 caracteres
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error generando hash", e);
        }
    }
}
