package globals;

import domain.JobRole;
import domain.Password;
import domain.SystemRole;
import domain.User;
import useCases.utility.UUIDGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@DisplayName("UserPopulator")
public class UserPopulatorTests {

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(UserPopulator.class, new UserPopulator());
    }

    @Test
    @DisplayName("returns list of 3 users when populateUsers called")
    void test02() {
        try (MockedConstruction<User> mockUser = Mockito.mockConstruction(User.class)) {
            try (MockedConstruction<Password> mockPassword = Mockito.mockConstruction(Password.class)) {
                try (MockedStatic<SystemRole> mockSystemRole = Mockito.mockStatic(SystemRole.class)) {
                    try (MockedStatic<JobRole> mockJobRole = Mockito.mockStatic(JobRole.class)) {
                        try (MockedStatic<UUIDGenerator> mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class)) {
                            mockUUIDGenerator.when(() -> UUIDGenerator.generate()).thenReturn(UUID.fromString("0000-00-00-00-000000"));
                            assertEquals(3, UserPopulator.populateUsers().size());
                        }
                    }
                }
            }
        }
    }

    @Test
    @DisplayName("returns users with correct emails when populateUsers called")
    void test03() {
        try (MockedConstruction<Password> mockPassword = Mockito.mockConstruction(Password.class)) {
            try (MockedStatic<SystemRole> mockSystemRole = Mockito.mockStatic(SystemRole.class)) {
                try (MockedStatic<JobRole> mockJobRole = Mockito.mockStatic(JobRole.class)) {
                    try (MockedStatic<UUIDGenerator> mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class)) {
                        mockUUIDGenerator.when(() -> UUIDGenerator.generate()).thenReturn(UUID.fromString("0000-00-00-00-000000"));
                        List<User> userList = UserPopulator.populateUsers();
                        assertEquals("manager@email.com", userList.get(0).getEmail());
                        assertEquals("staffuser@email.com", userList.get(1).getEmail());
                        assertEquals("admin@email.com", userList.get(2).getEmail());
                    }
                }
            }
        }
    }
}
