package globals;

import domain.JobRole;
import domain.Password;
import domain.SystemRole;
import domain.User;
import domain.utility.SHA512;
import useCases.utility.UUIDGenerator;

import java.util.ArrayList;
import java.util.List;

public class UserPopulator {
    public static List<User> populateUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User(UUIDGenerator.generate(), "Aaron", "Aaronson", "manager@email.com",
                new Password("password"), SystemRole.MANAGER, JobRole.SENIOR_DEVELOPER));
        users.add(new User(UUIDGenerator.generate(), "Barry", "Bartworth",
                "staffuser@email.com", new Password("password", new SHA512()), SystemRole.STAFF_USER,
                JobRole.SENIOR_DEVELOPER));
        users.add(new User(UUIDGenerator.generate(), "Catherine", "Curry", "admin@email.com",
                new Password("password"), SystemRole.ADMINISTRATOR, JobRole.SENIOR_DEVELOPER));

        return users;
    }
}
