package app.dao;

import app.model.User;
import java.util.Optional;

public interface UserDAO extends GenericDAO<User> {
    Optional<User> findByUsername(String username) throws Exception;
}
