package hotel;

public class InvalidStayException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidStayException(String message) {
        super(message);
    }
}
