package hotel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HotelManager {
    private List<Guest> bookings = new ArrayList<>();

    public List<Guest> getBookings() {
        return new ArrayList<>(bookings);
    }

    public void loadBookings(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            throw new FileNotFoundException(fileName + " not found");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                processBooking(line);
            }
        }
    }

    private void processBooking(String line) {
        String[] tokens = line.split(",");
        if (tokens.length != 4) {
            System.out.println("Error: Invalid record format - " + line);
            return;
        }

        String guestId = tokens[0].trim();
        String guestName = tokens[1].trim();
        String roomType = tokens[2].trim();
        String daysValue = tokens[3].trim();

        try {
            int daysStayed = Integer.parseInt(daysValue);
            Guest guest = createGuest(guestId, guestName, roomType, daysStayed);
            bookings.add(guest);
            System.out.println("Guest " + guestName + " processed successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid stay duration for guest " + guestName);
        } catch (InvalidRoomTypeException e) {
            System.out.println("Error: Invalid room type for guest " + guestName);
        } catch (InvalidStayException e) {
            System.out.println("Error: Invalid stay duration for guest " + guestName);
        }
    }

    private Guest createGuest(String guestId, String guestName, String roomType, int daysStayed)
            throws InvalidRoomTypeException, InvalidStayException {
        if (daysStayed <= 0) {
            throw new InvalidStayException("Stay duration must be greater than zero for guest " + guestName);
        }

        switch (roomType.toUpperCase()) {
            case "STANDARD":
                return new StandardRoom(guestId, guestName, daysStayed);
            case "DELUXE":
                return new DeluxeRoom(guestId, guestName, daysStayed);
            case "SUITE":
                return new SuiteRoom(guestId, guestName, daysStayed);
            default:
                throw new InvalidRoomTypeException("Invalid room type: " + roomType);
        }
    }

    public void generateReport(String outputFileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {
            writer.write("===== HOTEL BILL REPORT =====");
            writer.newLine();
            writer.newLine();

            for (Guest guest : bookings) {
                writer.write("Guest: " + guest.getGuestName());
                writer.newLine();
                writer.write("Room Type: " + guest.getRoomType());
                writer.newLine();
                writer.write("Days Stayed: " + guest.getDaysStayed());
                writer.newLine();
                writer.write("Total Bill: ₹" + (long) guest.calculateBill());
                writer.newLine();
                writer.newLine();
            }
        }
    }
}
