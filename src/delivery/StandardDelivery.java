package delivery;

public class StandardDelivery extends Delivery {
    private static final long serialVersionUID = 1L;

    public StandardDelivery() {
        super();
    }

    public StandardDelivery(String deliveryId, String customerName, double distance) {
        super(deliveryId, customerName, distance);
    }

    @Override
    public double calculateCost() {
        return distance * 5;
    }

    @Override
    public int getPriority() {
        return 1;
    }
}