package controllers.utility;

import controllers.interfaces.FilterableUserCollection;
import domain.User;

import java.util.Arrays;
import java.util.List;

public class UserListComponent implements FilterableUserCollection {
    private final List<User> list;

    public UserListComponent(User[] array) {
        this.list = Arrays.asList(array);
    }

    @Override
    public User[] getItems() {
        return list.toArray(new User[list.size()]);
    }
}
