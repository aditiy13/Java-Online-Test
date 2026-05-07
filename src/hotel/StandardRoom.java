package hotel;

public class StandardRoom extends Guest {
    private static final double TARIFF_PER_DAY = 2000.0;

    public StandardRoom(String guestId, String guestName, int daysStayed) {
        super(guestId, guestName, "STANDARD", daysStayed);
    }

    @Override
    public double calculateBill() {
        return TARIFF_PER_DAY * daysStayed;
    }
}
