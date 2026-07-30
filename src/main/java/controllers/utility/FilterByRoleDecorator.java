package controllers.utility;

import controllers.interfaces.FilterableUserCollection;
import domain.JobRole;
import domain.User;

import java.util.ArrayList;
import java.util.List;

public class FilterByRoleDecorator extends FilterDecorator implements FilterableUserCollection {
    private JobRole jobRole;

    public FilterByRoleDecorator(JobRole jobRole) {
        this.jobRole = jobRole;
    }

    @Override
    public User[] getItems() {
        ArrayList<User> list = new ArrayList<User>(List.of(super.getItems()));
        applyFilter(list, (User u) -> this.jobRole == u.getJobRole());
        return list.toArray(new User[list.size()]);
    }

}
