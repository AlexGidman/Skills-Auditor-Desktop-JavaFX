package domain;

import domain.interfaces.UserComponent;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class User implements UserComponent {
    private static final String EMAIL_REGEX = "^(.+)@(.+)$";
    private static final int MAX_EMAIL_LENGTH = 50;
    private UUID id;
    private FullName fullName;
    private String email;
    private Password password;
    private SystemRole systemRole;
    private JobRole jobRole;
    private ArrayList<StaffSkill> staffSkills = new ArrayList<StaffSkill>();
    private ArrayList<User> directReports = new ArrayList<User>();

    public User(UUID id, String firstName, String lastName, String email, Password password,
                SystemRole systemRole,
                JobRole jobRole) {
        setId(id);
        setFullName(new FullName(firstName, lastName));
        setEmail(email);
        setPassword(password);
        setSystemRole(systemRole);
        setJobRole(jobRole);
    }

    public UUID getId() {
        return id;
    }

    private void setId(UUID id) {
        Validator.isNull(id, "User id must not be null");
        this.id = id;
    }

    public String getFirstName() {
        return this.fullName.getFirstName();
    }

    public String getLastName() {
        return this.fullName.getLastName();
    }

    public void setFullName(FullName fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) throws IllegalArgumentException {
        Validator.isNull(email, "User email must not be null");
        Validator.isBlank(email, "User email must not be blank");
        Validator.matchesRegex(email, EMAIL_REGEX, "User email must be in correct format e.g. " +
                "example@email.com");
        Validator.isOverCharacterLimit(email, MAX_EMAIL_LENGTH,
                String.format("User email must not be longer than %d characters",
                        MAX_EMAIL_LENGTH));
        this.email = email;
    }

    public Password getPassword() {
        return password;
    }

    public void setPassword(Password password) {
        Validator.isNull(password, "User password must not be null");
        this.password = password;
    }

    public SystemRole getSystemRole() {
        return systemRole;
    }

    public void setSystemRole(SystemRole systemRole) {
        Validator.isNull(systemRole, "User system role must not be null");
        this.systemRole = systemRole;
    }

    public JobRole getJobRole() {
        return jobRole;
    }

    public void setJobRole(JobRole jobRole) {
        Validator.isNull(jobRole, "User job role must not be null");
        this.jobRole = jobRole;
    }

    public StaffSkill[] getStaffSkills() {
        return this.staffSkills.toArray(new StaffSkill[this.staffSkills.size()]);
    }

    public void addStaffSkill(StaffSkill staffSkill) throws EntryAlreadyExistsException, IllegalArgumentException {
        Validator.isNull(staffSkill, "Staff skill must not be null");
        checkIfAlreadyExists(staffSkill, this.staffSkills, "Staff skill already exists on User!");
        this.staffSkills.add(staffSkill);
    }

    public void removeStaffSkill(StaffSkill staffSkill) {
        Validator.isNull(staffSkill, "Staff skill must not be null");
        if (this.staffSkills.contains(staffSkill)) {
            this.staffSkills.remove(staffSkill);
        }
    }

    private List<User> getDirectReports() {
        return this.directReports;
    }

    @Override
    public User[] getAllReports() {
        List<User> reports = getDirectReports();
        List<User> tempReports = new ArrayList<User>(reports);
        if (reports.size() > 0) {
            for (UserComponent report : reports) {
                User[] toBeAdded = report.getAllReports();
                tempReports.addAll(List.of(toBeAdded));
            }
        }
        return tempReports.toArray(new User[this.directReports.size()]);
    }

    public void addDirectReport(User directReport) throws EntryAlreadyExistsException {
        Validator.isNull(directReport, "Direct report must not be null");
        checkIfAlreadyExists(directReport, this.directReports, "Direct report already exists on User!");
        this.directReports.add(directReport);
    }

    public void removeDirectReport(User directReport) {
        Validator.isNull(directReport, "Direct report must not be null");
        if (this.directReports.contains(directReport)) {
            this.directReports.remove(directReport);
        }
    }

    private <T> void checkIfAlreadyExists(T object, ArrayList<T> arrayList, String message) throws EntryAlreadyExistsException {
        if (arrayList.contains(object)) {
            throw new EntryAlreadyExistsException(message);
        }
    }

    @Override
    public String toString() {
        return String.format("%s", this.fullName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(this.email, user.email);
    }

}
