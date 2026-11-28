package entity;

public class Seat {
    private int seatID;
	private String seatNumber;
	private String seatClass;
	private double seatPrice;
	private boolean isAvailable;

    public Seat(int seatID, String seatNumber, String seatClass, double seatPrice, boolean isAvailable) {
		this.seatID = seatID;
		this.seatNumber = seatNumber;
		this.seatClass = seatClass;
		this.seatPrice = seatPrice;
		this.isAvailable = isAvailable;
	}

    // Getters
    public int getSeatId() {return seatID;}
	public String getSeatNumber() {return seatNumber;}
	public String getSeatClass() {return seatClass;}
	public double getSeatPrice() {return seatPrice;}
	public boolean getAvailability() {return isAvailable;}
	

    // Setter
	public void setAvailability(boolean value) {this.isAvailable = value;}
}
