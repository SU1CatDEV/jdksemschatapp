package su1cat.example.services.auth;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import java.util.Random;

public class SaltedPassword {

    private String saltedPassword;
    private String salt;

    public static String generateSalt(int saltLength) {
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        while(sb.length() < saltLength){
            sb.append(Integer.toHexString(r.nextInt()));
        }
        return sb.substring(0, saltLength);
    }

    public SaltedPassword(String salt, String password) {
        this.saltedPassword = password;
        this.salt = salt;
    }

    public SaltedPassword(int saltLength, String password) {
        this.salt = generateSalt(saltLength);
        this.saltedPassword = hashPassword(password, this.salt);
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (int i = 0; i < hash.length; i++) {
            String hex = Integer.toHexString(0xff & hash[i]);
            if(hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public static String hashPassword(String password, String salt) {
        MessageDigest digest;
        try {
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
        String plaintextSalted = salt.concat(password);
        byte[] hashedPasswordBytes = digest.digest(
                plaintextSalted.getBytes(StandardCharsets.UTF_8));
        return bytesToHex(hashedPasswordBytes);
    }

    public boolean checkPasswordEquals(String password, String salt) {
        return Objects.equals(saltedPassword, hashPassword(password, salt));
    }

    public String getSaltedPassword() {
        return saltedPassword;
    }

    public void setSaltedPassword(String saltedPassword) {
        this.saltedPassword = saltedPassword;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }
}
