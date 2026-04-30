package delivery;

public class DeliveryFactory {
    
    public static Delivery createDelivery(String type, String deliveryId, 
            String customerName, double distance) {
        
        if (type == null) {
            throw new IllegalArgumentException("Delivery type cannot be null");
        }
        
        switch (type.toLowerCase()) {
            case "standard":
                return new StandardDelivery(deliveryId, customerName, distance);
            case "express":
                return new ExpressDelivery(deliveryId, customerName, distance);
            case "fragile":
                return new FragileDelivery(deliveryId, customerName, distance);
            default:
                throw new IllegalArgumentException("Unknown delivery type: " + type);
        }
    }
    
    public static Delivery parseDelivery(String line) throws IllegalArgumentException {
        try {
            String[] parts = line.split(",");
            if (parts.length != 4) {
                throw new IllegalArgumentException("Invalid line format: " + line);
            }
            
            String deliveryId = parts[0].trim();
            String type = parts[1].trim();
            String customerName = parts[2].trim();
            double distance = Double.parseDouble(parts[3].trim());
            
            if (deliveryId.isEmpty() || type.isEmpty() || customerName.isEmpty()) {
                throw new IllegalArgumentException("Empty field in line: " + line);
            }
            
            if (distance < 0) {
                throw new IllegalArgumentException("Distance cannot be negative: " + distance);
            }
            
            return createDelivery(type, deliveryId, customerName, distance);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid distance value in line: " + line);
        }
    }
}