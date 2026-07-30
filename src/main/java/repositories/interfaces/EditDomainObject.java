package repositories.interfaces;

import exceptions.EntryAlreadyExistsException;

public interface EditDomainObject<T> {
    void edit(T object) throws EntryAlreadyExistsException;
}
