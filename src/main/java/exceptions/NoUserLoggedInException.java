package exceptions;

public class NoUserLoggedInException extends Exception {
    private String errorMessage;

    public NoUserLoggedInException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getMessage() {
        return errorMessage;
    }
}
