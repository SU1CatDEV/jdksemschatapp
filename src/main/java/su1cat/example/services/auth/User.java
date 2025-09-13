package su1cat.example.services.auth;

public class User {
    private String username;
    private SaltedPassword password;

    public User(String username, SaltedPassword password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public SaltedPassword getPassword() {
        return password;
    }

    public void setPassword(SaltedPassword password) {
        this.password = password;
    }
}
