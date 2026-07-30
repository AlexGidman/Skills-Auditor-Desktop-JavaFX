package domain;

import domain.interfaces.HashAlgorithm;
import domain.utility.Validator;

import static globals.Constants.DEFAULT_HASH_ALGORITHM;

public class Password {
    private static final int MINIMUM_PASSWORD_LENGTH = 8;
    private static final int MAXIMUM_PASSWORD_LENGTH = 50;
    private final HashAlgorithm hashAlgorithm;
    private String passwordHash;

    public Password(String password) throws IllegalArgumentException {
        this(password, DEFAULT_HASH_ALGORITHM);
    }

    public Password(String password, HashAlgorithm hashAlgorithm) throws IllegalArgumentException {
        Validator.isNull(hashAlgorithm, "Hash algorithm must not be null");
        this.hashAlgorithm = hashAlgorithm;
        setPasswordHash(password);
    }

    public void setPasswordHash(String password) throws IllegalArgumentException {
        Validator.isNull(password, "Password must not be null");
        Validator.isUnderCharacterMinimum(password, MINIMUM_PASSWORD_LENGTH,
                String.format("Password must be more than %d characters",
                        MINIMUM_PASSWORD_LENGTH));
        Validator.isOverCharacterLimit(password, MAXIMUM_PASSWORD_LENGTH,
                String.format("Password must be less than %d characters",
                        MAXIMUM_PASSWORD_LENGTH));
        this.passwordHash = hashAlgorithm.generateHash(password);
    }

    public boolean checkPasswordMatches(String password) {
        return passwordHash.equals(hashAlgorithm.generateHash(password));
    }

}
