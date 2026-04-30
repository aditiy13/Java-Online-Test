package delivery;

public enum DeliveryStatus {
    CREATED,
    IN_TRANSIT,
    DELIVERED;

    public boolean canTransitionTo(DeliveryStatus newStatus) {
        if (this == CREATED && newStatus == IN_TRANSIT) {
            return true;
        }
        if (this == IN_TRANSIT && newStatus == DELIVERED) {
            return true;
        }
        return false;
    }
}