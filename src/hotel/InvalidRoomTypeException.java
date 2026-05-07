package hotel;

public class InvalidRoomTypeException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidRoomTypeException(String message) {
        super(message);
    }
}
