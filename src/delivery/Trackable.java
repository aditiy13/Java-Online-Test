package delivery;

public interface Trackable {
    void updateStatus(String status);
    String getStatus();
}