package dreamdev.moniepoint.exceptions;

public class DuplicateUserException extends UserManagementAppException {
    public DuplicateUserException(String message) {
        super(message);
    }
}
