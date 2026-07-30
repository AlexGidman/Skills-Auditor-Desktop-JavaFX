package useCases;

import domain.User;
import exceptions.EntryAlreadyExistsException;
import exceptions.UserDoesNotExistException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import repositories.UserRepositoryImpl;
import repositories.interfaces.UserRepository;

import java.util.Arrays;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("AddDirectReport")
public class AddDirectReportTests {
    static final UUID VALID_REPORT_ID = UUID.fromString("0000-00-00-00-000000");
    static final UUID VALID_USER_ID = UUID.fromString("1111-11-11-11-111111");
    static UserRepository userRepository = Mockito.mock(UserRepositoryImpl.class);

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(AddDirectReport.class, new AddDirectReport(userRepository));
    }

    @Test
    @DisplayName("adds direct report to user in userRespository when execute passed valid user ids")
    void test02() throws EntryAlreadyExistsException {
        User user = Mockito.mock(User.class);
        User report = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);
        when(report.getId()).thenReturn(VALID_REPORT_ID);

        when(userRepository.getAll()).thenReturn(Arrays.asList(user, report));
        AddDirectReport addDirectReport = new AddDirectReport(userRepository);

        assertDoesNotThrow(() -> addDirectReport.execute(VALID_REPORT_ID, VALID_USER_ID));
        verify(user).addDirectReport(report);
    }

    @Test
    @DisplayName("throws EntryAlreadyExistsException when execute passed report id that already " +
            "exists in users DirectReports")
    void test03() throws EntryAlreadyExistsException {
        EntryAlreadyExistsException EXCEPTION = Mockito.mock(EntryAlreadyExistsException.class);
        User user = Mockito.mock(User.class);
        User report = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);
        when(report.getId()).thenReturn(VALID_REPORT_ID);
        doThrow(EXCEPTION).when(user).addDirectReport(report);

        when(userRepository.getAll()).thenReturn(Arrays.asList(user, report));
        AddDirectReport addDirectReport = new AddDirectReport(userRepository);

        assertThrows(EntryAlreadyExistsException.class,
                () -> addDirectReport.execute(VALID_REPORT_ID, VALID_USER_ID));
        verify(user).addDirectReport(report);
    }

    @Test
    @DisplayName("throws UserDoesNotExistException when execute passed user id that does not " +
            "exist in userRepository")
    void test04() {
        User report = Mockito.mock(User.class);
        when(report.getId()).thenReturn(VALID_REPORT_ID);

        when(userRepository.getAll()).thenReturn(Arrays.asList(report));
        AddDirectReport addDirectReport = new AddDirectReport(userRepository);

        assertThrows(UserDoesNotExistException.class,
                () -> addDirectReport.execute(VALID_REPORT_ID, VALID_USER_ID));
    }

    @Test
    @DisplayName("throws UserDoesNotExistException when execute passed report id that does not " +
            "exist in userRepository")
    void test05() {
        User user = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);

        when(userRepository.getAll()).thenReturn(Arrays.asList(user));
        AddDirectReport addDirectReport = new AddDirectReport(userRepository);

        assertThrows(UserDoesNotExistException.class,
                () -> addDirectReport.execute(VALID_REPORT_ID, VALID_USER_ID));
    }


}