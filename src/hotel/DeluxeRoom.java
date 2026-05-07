package hotel;

public class DeluxeRoom extends Guest {
    private static final double TARIFF_PER_DAY = 4000.0;

    public DeluxeRoom(String guestId, String guestName, int daysStayed) {
        super(guestId, guestName, "DELUXE", daysStayed);
    }

    @Override
    public double calculateBill() {
        return TARIFF_PER_DAY * daysStayed;
    }
}
