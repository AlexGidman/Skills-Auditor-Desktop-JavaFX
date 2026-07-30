package exceptions;

public class SkillDoesNotExistException extends Exception {
    private String errorMessage;

    public SkillDoesNotExistException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getMessage() {
        return errorMessage;
    }
}
