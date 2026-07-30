package exceptions;

public class InvalidPasswordException extends Exception {
    private String errorMessage;

    public InvalidPasswordException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getMessage() {
        return errorMessage;
    }
}
