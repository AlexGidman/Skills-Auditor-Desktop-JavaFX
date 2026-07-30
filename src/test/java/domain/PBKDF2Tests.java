package domain;

import domain.utility.PBKDF2;
import domain.utility.Validator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@DisplayName("PBKDF2")
public class PBKDF2Tests {
    static MockedStatic<Validator> mockValidator;


    @BeforeAll
    static void setup() {
        mockValidator = Mockito.mockStatic(Validator.class);
        mockValidator.when(() -> Validator.isNull(eq(null), anyString()))
                .thenThrow(new IllegalArgumentException());
    }

    @AfterAll
    static void teardown() {
        mockValidator.close();
    }

    @Test
    @DisplayName("initialises without throwing an exception")
    void test01() {
        try (MockedStatic<SecretKeyFactory> mockSecretKeyFactory = Mockito.mockStatic(SecretKeyFactory.class)) {
            assertDoesNotThrow(() -> new PBKDF2());
        }
    }

    @Test
    @DisplayName("returns String when valid password passed to generateHash")
    void test02() throws InvalidKeySpecException {
        try (MockedStatic<SecretKeyFactory> mockSecretKeyFactory = Mockito.mockStatic(SecretKeyFactory.class)) {
            try (MockedConstruction<PBEKeySpec> mockPBEKeySpec =
                         Mockito.mockConstruction(PBEKeySpec.class)) {
                SecretKeyFactory MOCK_SKF_INSTANCE = Mockito.mock(SecretKeyFactory.class);
                SecretKey MOCK_SECRET_KEY = Mockito.mock(SecretKey.class);
                byte[] MOCK_HASH_IN_BYTES = new byte[16];
                new Random().nextBytes(MOCK_HASH_IN_BYTES);
                when(MOCK_SECRET_KEY.getEncoded()).thenReturn(MOCK_HASH_IN_BYTES);
                when(MOCK_SKF_INSTANCE.generateSecret(any())).thenReturn(MOCK_SECRET_KEY);
                mockSecretKeyFactory.when(() -> SecretKeyFactory.getInstance(
                        "PBKDF2WithHmacSHA512")).thenReturn(MOCK_SKF_INSTANCE);
                PBKDF2 pbkdf2 = new PBKDF2();
                assertInstanceOf(String.class, pbkdf2.generateHash("MockPassword"));
            }
        }
    }

    @Test
    @DisplayName("throws IllegalArgumentException when generateHash passed null password value ")
    void test03() {
        try (MockedStatic<SecretKeyFactory> mockSecretKeyFactory = Mockito.mockStatic(SecretKeyFactory.class)) {
            PBKDF2 pbkdf2 = new PBKDF2();
            assertThrows(IllegalArgumentException.class, () -> pbkdf2.generateHash(null));
        }
    }
}
