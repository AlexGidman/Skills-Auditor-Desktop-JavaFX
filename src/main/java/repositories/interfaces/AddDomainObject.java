package repositories.interfaces;

import exceptions.EntryAlreadyExistsException;

public interface AddDomainObject<T> {
    void add(T object) throws EntryAlreadyExistsException;
}
