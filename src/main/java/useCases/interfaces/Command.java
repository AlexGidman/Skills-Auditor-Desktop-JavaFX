package useCases.interfaces;

public interface Command {
    Object execute(Object... args)
            throws Exception;
}
