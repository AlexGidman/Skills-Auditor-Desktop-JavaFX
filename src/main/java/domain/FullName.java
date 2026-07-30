package domain;

import domain.utility.Validator;

public class FullName {
    private final int MAX_FIRST_NAME_LENGTH = 15;
    private final int MAX_LAST_NAME_LENGTH = 15;
    private String firstName;
    private String lastName;

    public FullName(String firstName, String lastName) throws IllegalArgumentException {
        setFirstName(firstName);
        setLastName(lastName);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) throws IllegalArgumentException {
        Validator.isNull(firstName, "First name must not be null");
        Validator.isBlank(firstName, "First name must not be blank");
        Validator.isOverCharacterLimit(firstName, MAX_FIRST_NAME_LENGTH,
                String.format("First name must not be longer than %d characters", MAX_FIRST_NAME_LENGTH));
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) throws IllegalArgumentException {
        Validator.isNull(lastName, "Last name must not be null");
        Validator.isBlank(lastName, "Last name must not be blank");
        Validator.isOverCharacterLimit(lastName, MAX_LAST_NAME_LENGTH,
                String.format("Last name must not be longer than %d characters",
                        MAX_LAST_NAME_LENGTH));
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return String.format("%s %s",
                firstName,
                lastName);
    }
}
