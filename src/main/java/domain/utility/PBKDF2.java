package domain.utility;

import domain.interfaces.HashAlgorithm;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

public class PBKDF2 implements HashAlgorithm {
    private SecretKeyFactory skf;
    private byte[] salt;


    public PBKDF2() {
        this.salt = generateSalt();
        try {
            this.skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String generateHash(String password) throws IllegalArgumentException {
        Validator.isNull(password, "Password must not be null");
        char[] passwordChars = password.toCharArray();
        PBEKeySpec spec = new PBEKeySpec(passwordChars, this.salt, 10000, 512);
        SecretKey key = null;
        try {
            key = skf.generateSecret(spec);
        } catch (InvalidKeySpecException e) {
            e.printStackTrace();
        }
        assert key != null;
        byte[] hashInBytes = key.getEncoded();
        StringBuilder sb = new StringBuilder();
        for (byte b : hashInBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private byte[] generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return salt;
    }
}
