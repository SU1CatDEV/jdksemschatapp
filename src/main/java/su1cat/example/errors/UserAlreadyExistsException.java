package su1cat.example.errors;

public class UserAlreadyExistsException extends SecurityException {
    public UserAlreadyExistsException() {}

    public UserAlreadyExistsException(String message)
    {
        super(message);
    }
}
