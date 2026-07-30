package domain.utility;

public class Validator {
    public static void isNull(Object attributeToCheck, String messageIfError)
            throws IllegalArgumentException {
        if (attributeToCheck == null) {
            throw new IllegalArgumentException(messageIfError);
        }
    }

    public static void isBlank(String attributeToCheck, String messageIfError)
            throws IllegalArgumentException {
        if (attributeToCheck.isBlank()) {
            throw new IllegalArgumentException(messageIfError);
        }
    }

    public static void isOverCharacterLimit(String attributeToCheck, int limit, String messageIfError)
            throws IllegalArgumentException {
        if (attributeToCheck.length() > limit) {
            throw new IllegalArgumentException(messageIfError);
        }
    }

    public static void isUnderCharacterMinimum(String attributeToCheck, int minimum, String messageIfError)
            throws IllegalArgumentException {
        if (attributeToCheck.length() < minimum) {
            throw new IllegalArgumentException(messageIfError);
        }
    }

    public static void matchesRegex(String attributeToCheck, String regex, String messageIfError)
            throws IllegalArgumentException {
        if (!attributeToCheck.matches(regex)) {
            throw new IllegalArgumentException(messageIfError);
        }
    }
}
