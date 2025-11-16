package repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {
    Optional<T> findById(int id);
    List<T> findAll();
    T create(T entity) throws Exception;
    T update(T entity) throws Exception;
    boolean delete(int id) throws Exception;
}
