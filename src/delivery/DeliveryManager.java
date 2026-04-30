package delivery;

import java.io.*;
import java.util.*;

public class DeliveryManager {
    private ArrayList<Delivery> deliveries;
    private HashMap<String, Delivery> deliveryMap;
    private PriorityQueue<Delivery> priorityQueue;
    
    public DeliveryManager() {
        deliveries = new ArrayList<>();
        deliveryMap = new HashMap<>();
        priorityQueue = new PriorityQueue<>(
            (d1, d2) -> Integer.compare(d2.getPriority(), d1.getPriority())
        );
    }
    
    public void addDelivery(Delivery delivery) {
        deliveries.add(delivery);
        deliveryMap.put(delivery.getDeliveryId(), delivery);
        priorityQueue.offer(delivery);
    }
    
    public Delivery searchById(String deliveryId) {
        return deliveryMap.get(deliveryId);
    }
    
    public void loadFromFile(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("Input file not found: " + filePath);
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            int successCount = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                
                if (line.isEmpty()) {
                    continue;
                }
                
                try {
                    Delivery delivery = DeliveryFactory.parseDelivery(line);
                    addDelivery(delivery);
                    successCount++;
                } catch (Exception e) {
                    System.err.println("Error on line " + lineNumber + ": " + e.getMessage());
                }
            }
            
            System.out.println("Loaded " + successCount + " deliveries from file.");
        }
    }
    
    public void processDeliveries() {
        System.out.println("\n===== Processing Queue =====");
        PriorityQueue<Delivery> tempQueue = new PriorityQueue<>(
            (d1, d2) -> Integer.compare(d2.getPriority(), d1.getPriority())
        );
        tempQueue.addAll(deliveries);
        
        while (!tempQueue.isEmpty()) {
            Delivery d = tempQueue.poll();
            String priorityLevel = d.getPriority() == 3 ? "High Priority" : 
                                  d.getPriority() == 2 ? "Medium Priority" : "Normal";
            System.out.println("Processing: " + d.getDeliveryId() + " (" + priorityLevel + ")");
        }
    }
    
    public void serialize(String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filePath))) {
            oos.writeObject(deliveries);
            System.out.println("\n===== Serialization =====");
            System.out.println("Data saved successfully.");
        }
    }
    
    public List<Delivery> deserialize(String filePath) throws IOException, 
            ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filePath))) {
            @SuppressWarnings("unchecked")
            ArrayList<Delivery> restored = (ArrayList<Delivery>) ois.readObject();
            
            deliveries.clear();
            deliveryMap.clear();
            priorityQueue.clear();
            
            for (Delivery d : restored) {
                deliveries.add(d);
                deliveryMap.put(d.getDeliveryId(), d);
                priorityQueue.offer(d);
            }
            
            System.out.println("\n===== After Deserialization =====");
            System.out.println("Restored " + restored.size() + " deliveries.");
            
            return restored;
        }
    }
    
    public double getTotalRevenue() {
        double total = 0;
        for (Delivery d : deliveries) {
            total += d.calculateCost();
        }
        return total;
    }
    
    public Map<String, Integer> getDeliveryCountByType() {
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("Standard", 0);
        countMap.put("Express", 0);
        countMap.put("Fragile", 0);
        
        for (Delivery d : deliveries) {
            String type = d.getClass().getSimpleName().replace("Delivery", "");
            countMap.put(type, countMap.getOrDefault(type, 0) + 1);
        }
        
        return countMap;
    }
    
    public List<Delivery> getTopNDistancedDeliveries(int n) {
        List<Delivery> sorted = new ArrayList<>(deliveries);
        sorted.sort((d1, d2) -> Double.compare(d2.getDistance(), d1.getDistance()));
        
        return sorted.subList(0, Math.min(n, sorted.size()));
    }
    
    public ArrayList<Delivery> getAllDeliveries() {
        return deliveries;
    }
    
    public List<Delivery> sortByCostDescending() {
        List<Delivery> sorted = new ArrayList<>(deliveries);
        sorted.sort(new CostComparator());
        return sorted;
    }
    
    public List<Delivery> sortByDistanceAscending() {
        List<Delivery> sorted = new ArrayList<>(deliveries);
        sorted.sort(new DistanceComparator());
        return sorted;
    }
}