package useCases;

import globals.State;
import useCases.interfaces.Command;

import java.util.Optional;

public class LogOutUser implements Command {

    @Override
    public Object execute(Object... args) {
        State.setCurrentUser(Optional.empty());
        return null;
    }
}
