package delivery;

public class FragileDelivery extends Delivery {
    private static final long serialVersionUID = 1L;
    
    public FragileDelivery() {
        super();
    }
    
    public FragileDelivery(String deliveryId, String customerName, double distance) {
        super(deliveryId, customerName, distance);
    }
    
    @Override
    public double calculateCost() {
        return distance * 8 + 100;
    }
    
    @Override
    public int getPriority() {
        return 2;
    }
}