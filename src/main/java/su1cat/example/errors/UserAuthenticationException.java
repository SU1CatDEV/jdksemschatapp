package su1cat.example.errors;

public class UserAuthenticationException extends SecurityException {
    public UserAuthenticationException() {}

    public UserAuthenticationException(String message)
    {
        super(message);
    }
}
