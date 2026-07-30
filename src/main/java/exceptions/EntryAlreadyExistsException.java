package exceptions;

public class EntryAlreadyExistsException extends Exception {
    private String errorMessage;

    public EntryAlreadyExistsException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getMessage() {
        return errorMessage;
    }
}
