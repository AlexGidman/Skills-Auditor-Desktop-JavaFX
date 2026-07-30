package exceptions;

public class UserDoesNotExistException extends Exception {
    private String errorMessage;

    public UserDoesNotExistException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getMessage() {
        return errorMessage;
    }
}
