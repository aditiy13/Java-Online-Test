package delivery;

import java.io.Serializable;

public abstract class Delivery implements Serializable, Trackable {
    private static final long serialVersionUID = 1L;

    protected String deliveryId;
    protected String customerName;
    protected double distance;
    protected DeliveryStatus status;

    public Delivery() {
        this.status = DeliveryStatus.CREATED;
    }

    public Delivery(String deliveryId, String customerName, double distance) {
        this.deliveryId = deliveryId;
        this.customerName = customerName;
        this.distance = distance;
        this.status = DeliveryStatus.CREATED;
    }

    public abstract double calculateCost();

    public abstract int getPriority();

    @Override
    public String toString() {
        return String.format("%s | %s | Cost: %.1f | Priority: %d | Status: %s",
                deliveryId,
                getClass().getSimpleName().replace("Delivery", ""),
                calculateCost(),
                getPriority(),
                status);
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(String deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public DeliveryStatus getDeliveryStatus() {
        return status;
    }

    @Override
    public void updateStatus(String status) {
        try {
            DeliveryStatus newStatus = DeliveryStatus.valueOf(status);
            if (this.status.canTransitionTo(newStatus)) {
                this.status = newStatus;
            } else {
                throw new IllegalStateException(
                        "Invalid status transition from " + this.status + " to " + newStatus);
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
    }

    @Override
    public String getStatus() {
        return status.toString();
    }
}