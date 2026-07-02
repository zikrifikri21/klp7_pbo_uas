package app.service;

import app.dao.UserDAO;
import app.dao.impl.PostgreSQLUserDAO;
import app.model.User;
import app.config.DatabaseConfig;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public class UserService {
    private final UserDAO userDAO;

    public UserService() {
        try {
            Connection conn = DatabaseConfig.getConnection();
            this.userDAO = new PostgreSQLUserDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize UserService", e);
        }
    }

    public boolean login(String username, String password) {
        try {
            Optional<User> user = userDAO.findByUsername(username);
            if (user.isPresent()) {
                return BCrypt.checkpw(password, user.get().getPassword());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void registerAdmin(String username, String password) throws Exception {
        String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
        User user = new User(null, username, hashed, "ADMIN");
        userDAO.create(user);
    }

    public List<User> getAllUsers() throws Exception {
        return userDAO.findAll();
    }

    public void deleteUser(Long id) throws Exception {
        userDAO.delete(id);
    }
}
