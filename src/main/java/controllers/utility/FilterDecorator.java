package controllers.utility;

import controllers.interfaces.FilterableUserCollection;
import domain.User;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.function.Predicate;

public abstract class FilterDecorator implements FilterableUserCollection {
    private FilterableUserCollection component;

    public void setComponent(FilterableUserCollection component) {
        this.component = component;
    }

    @Override
    public User[] getItems() {
        if (component != null) {
            return component.getItems();
        }
        return null;
    }

    protected <T> void applyFilter(ArrayList<T> list, Predicate<T> predicate) {
        ListIterator<T> iter = list.listIterator();
        while (iter.hasNext()) {
            if (!predicate.test(iter.next())) {
                iter.remove();
            }
        }
    }
}
