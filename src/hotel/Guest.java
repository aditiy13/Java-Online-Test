package hotel;

public abstract class Guest {
    protected String guestId;
    protected String guestName;
    protected String roomType;
    protected int daysStayed;

    public Guest(String guestId, String guestName, String roomType, int daysStayed) {
        this.guestId = guestId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.daysStayed = daysStayed;
    }

    public String getGuestId() {
        return guestId;
    }

    public void setGuestId(String guestId) {
        this.guestId = guestId;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getDaysStayed() {
        return daysStayed;
    }

    public void setDaysStayed(int daysStayed) {
        this.daysStayed = daysStayed;
    }

    public abstract double calculateBill();
}
