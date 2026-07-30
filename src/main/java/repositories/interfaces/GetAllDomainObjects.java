package repositories.interfaces;

import java.util.List;

public interface GetAllDomainObjects<T> {
    List<T> getAll();
}
