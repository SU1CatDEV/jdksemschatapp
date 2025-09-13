package su1cat.example.errors;

public class UserNotFoundException extends SecurityException {
    public UserNotFoundException() {}

    public UserNotFoundException(String message)
    {
        super(message);
    }
}
