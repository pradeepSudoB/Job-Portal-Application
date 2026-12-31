package com.pradeep.jobportal;

import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

// Salted PBKDF2 for passwords, SHA-256 for login tokens (both built into Java)
final class Passwords {
    private static final SecureRandom RANDOM = new SecureRandom();

    static String hash(String password) {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        return encode(salt) + ":" + encode(derive(password, salt));
    }

    static boolean matches(String password, String stored) {
        String[] p = stored.split(":");
        return MessageDigest.isEqual(derive(password, Base64.getDecoder().decode(p[0])), Base64.getDecoder().decode(p[1]));
    }

    static String newToken() {
        byte[] b = new byte[32];
        RANDOM.nextBytes(b);
        return encode(b);
    }

    static String sha256(String value) {
        try {
            return encode(MessageDigest.getInstance("SHA-256").digest(value.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }

    private static byte[] derive(String password, byte[] salt) {
        try {
            var spec = new PBEKeySpec(password.toCharArray(), salt, 600_000, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) { throw new AssertionError(e); }
    }

    private static String encode(byte[] b) { return Base64.getEncoder().encodeToString(b); }
}
