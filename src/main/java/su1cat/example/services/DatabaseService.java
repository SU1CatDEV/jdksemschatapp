package su1cat.example.services;

import su1cat.example.repository.UsersRepository;
import su1cat.example.errors.UserAlreadyExistsException;
import su1cat.example.errors.UserAuthenticationException;
import su1cat.example.errors.UserNotFoundException;
import su1cat.example.repository.UsersRepository;
import su1cat.example.services.auth.SaltedPassword;
import su1cat.example.services.auth.User;

import java.util.HashMap;

public class DatabaseService {
    private UsersRepository usersRepository;
    private static HashMap<String, SaltedPassword> users = new HashMap<>();

    private final String DB_PATH = "src/users.txt";

    public DatabaseService() {
        this.usersRepository = new UsersRepository();
        DatabaseService.users = usersRepository.readDatabase(DB_PATH);
    }

    public User authenticateUser(String username, String password) throws UserAuthenticationException {
        if (!users.containsKey(username)) {
            throw new UserNotFoundException();
        }
        SaltedPassword saltedPassword = users.get(username);
        if (saltedPassword.checkPasswordEquals(password, saltedPassword.getSalt())) {
            return new User(username, users.get(username));
        } else {
            throw new UserAuthenticationException();
        }
    }

    public User registerUser(String username, String password) {
        if (users.containsKey(username)) {
            throw new UserAlreadyExistsException();
        }
        SaltedPassword saltedPassword = new SaltedPassword(16, password);
        User user = new User(username, saltedPassword);
        users.put(username, saltedPassword);
        usersRepository.registerUser(DB_PATH, user);
        return user;
    }
}
