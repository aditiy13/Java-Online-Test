package hotel;

import java.io.FileNotFoundException;
import java.io.IOException;

public class HotelApp {
    public static void main(String[] args) {
        HotelManager manager = new HotelManager();
        String inputFile = "bookings.txt";
        String reportFile = "report.txt";

        try {
            manager.loadBookings(inputFile);
        } catch (FileNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
            return;
        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
            return;
        }

        if (manager.getBookings().isEmpty()) {
            System.out.println("No valid bookings found. Report generation skipped.");
            return;
        }

        try {
            manager.generateReport(reportFile);
            System.out.println("Report generated successfully.");
        } catch (IOException e) {
            System.err.println("Unable to write report: " + e.getMessage());
        }
    }
}
