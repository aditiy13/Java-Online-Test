package hotel;

public class SuiteRoom extends Guest {
    private static final double TARIFF_PER_DAY = 7000.0;

    public SuiteRoom(String guestId, String guestName, int daysStayed) {
        super(guestId, guestName, "SUITE", daysStayed);
    }

    @Override
    public double calculateBill() {
        return TARIFF_PER_DAY * daysStayed;
    }
}
