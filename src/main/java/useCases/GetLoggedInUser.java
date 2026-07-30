package useCases;

import exceptions.NoUserLoggedInException;
import globals.State;
import useCases.interfaces.Command;

public class GetLoggedInUser implements Command {

    @Override
    public Object execute(Object... args) throws NoUserLoggedInException {
        return State.getCurrentUser();
    }
}
