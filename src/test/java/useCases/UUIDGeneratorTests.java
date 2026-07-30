package useCases;

import useCases.utility.UUIDGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@DisplayName("UUIDGenerator")
public class UUIDGeneratorTests {
    @Test
    @DisplayName("returns UUID when generate called")
    void test01() {
        final UUID uuid = UUID.fromString("0000-00-00-00-000000");

        try (MockedStatic<UUID> mock = Mockito.mockStatic(UUID.class)) {
            when(UUID.randomUUID()).thenReturn(uuid);
            assertEquals(UUIDGenerator.generate(), uuid);
        }
    }
}
