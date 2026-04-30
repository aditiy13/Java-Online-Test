package delivery;

import java.io.*;
import java.util.*;

public class MainApp {
    
    public static void main(String[] args) {
        DeliveryManager manager = new DeliveryManager();
        
        System.out.println("===== QuickDrop Delivery & Tracking System =====\n");
        
        System.out.println("===== Loading from File =====");
        try {
            manager.loadFromFile("input.txt");
        } catch (FileNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
            System.out.println("Creating sample deliveries...");
            
            manager.addDelivery(DeliveryFactory.createDelivery("Standard", "D101", "John", 12.5));
            manager.addDelivery(DeliveryFactory.createDelivery("Express", "D102", "Alice", 10.0));
            manager.addDelivery(DeliveryFactory.createDelivery("Fragile", "D103", "Bob", 8.0));
            manager.addDelivery(DeliveryFactory.createDelivery("Express", "D104", "Sam", 15.0));
        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
        }
        
        System.out.println("\n===== All Deliveries =====");
        for (Delivery d : manager.getAllDeliveries()) {
            System.out.println(d);
        }
        
        System.out.println("\n===== Sorted by Cost (Desc) =====");
        List<Delivery> sortedByCost = manager.sortByCostDescending();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sortedByCost.size(); i++) {
            if (i > 0) sb.append(" > ");
            sb.append(sortedByCost.get(i).getDeliveryId());
        }
        System.out.println(sb.toString());
        
        manager.processDeliveries();
        
        System.out.println("\n===== Revenue =====");
        System.out.printf("Total Revenue: %.1f%n", manager.getTotalRevenue());
        
        System.out.println("\n===== Delivery Count By Type =====");
        Map<String, Integer> countMap = manager.getDeliveryCountByType();
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        try {
            manager.serialize("deliveries.ser");
        } catch (IOException e) {
            System.err.println("Serialization Error: " + e.getMessage());
        }
        
        try {
            manager.deserialize("deliveries.ser");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization Error: " + e.getMessage());
        }
        
        System.out.println("\n===== Search Test =====");
        Delivery found = manager.searchById("D102");
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Delivery not found");
        }
        
        System.out.println("\n===== Status Transition Test =====");
        try {
            Delivery testDelivery = manager.searchById("D101");
            if (testDelivery != null) {
                System.out.println("Current status: " + testDelivery.getStatus());
                testDelivery.updateStatus("IN_TRANSIT");
                System.out.println("After updateStatus(IN_TRANSIT): " + testDelivery.getStatus());
                testDelivery.updateStatus("DELIVERED");
                System.out.println("After updateStatus(DELIVERED): " + testDelivery.getStatus());
                
                System.out.println("\nTesting invalid transition...");
                testDelivery.updateStatus("CREATED");
            }
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
        
        System.out.println("\n===== Top 3 Distanced Deliveries =====");
        List<Delivery> topDistanced = manager.getTopNDistancedDeliveries(3);
        for (Delivery d : topDistanced) {
            System.out.println(d.getDeliveryId() + " - Distance: " + d.getDistance() + " km");
        }
        
        System.out.println("\n===== Program Completed =====");
    }
}