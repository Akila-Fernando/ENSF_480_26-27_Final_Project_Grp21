package entity;

import java.time.LocalDateTime;

public class Reservation {
    private User passenger;
    private int reservationID;

    private boolean isReturn = false;
	private Flight departureFlight;
	private Flight returnFlight;

	private String firstName;
	private String lastName;
	private String dateOfBirth;

	private Seat departureSeat;
	private Seat arrivalSeat;

	private boolean checkedIn = false;
	private LocalDateTime dateBooked;
	private String status = "Pending";

    public Reservation(User user, Flight departureFlight, String firstName, String lastName, String dateOfBirth){
        this.passenger = user;
        this.departureFlight = departureFlight;
		this.firstName = firstName;
		this.lastName = lastName;
		this.dateOfBirth = dateOfBirth;
    }

    // Getters
    public User getUser() {return passenger;}
    public int getReservationId() { return reservationID;}

    public boolean getIsReturn() { return isReturn;}
	public Flight getDepartureFlight() {return departureFlight;}
	public Flight getReturnFlight() {return returnFlight;}

	public String getFirstName() { return firstName;}
	public String getLastName() { return lastName;}
	public String getDateOfBirth() { return dateOfBirth;}

    public Seat getDepartureSeat() { return departureSeat;}
	public Seat getReturnSeat() { return arrivalSeat;}

	public boolean getCheckedIn() { return checkedIn;}
	public LocalDateTime getDateBooked() {return dateBooked;}
    public String getStatus() { return status;}
	

    // Setters
    public void setReservationID(int id){this.reservationID = id;}
    public void setDepartureFlight(Flight flight) {this.departureFlight = flight;}
    public void setReturnFlight(Flight flight){this.returnFlight = flight;}

    public void setFirstName(String name) { this.firstName = name;}
	public void setLastName(String name) {this.lastName = name;}
	public void setDateOfBirth(String date) {this.dateOfBirth = date;}

	public void setDepartureSeat(Seat seat) { this.departureSeat = seat; }
	public void setReturnSeat(Seat seat) { this.arrivalSeat = seat;}
	public void setIsReturn() {this.isReturn = true;}

	public void setCheckedIn() {this.checkedIn = true;}
    public void setDateBooked (LocalDateTime date) {this.dateBooked = date;}
	public void setStatus(String status) {this.status = status;}
}