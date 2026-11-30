package control;
import entity.*;
import java.util.List;
import java.time.LocalDate;
import java.time.format.*;
public class FlightAgentController {
    private final UserDAO userDAO = new UserDAO();
    private final ReservationDAO reservationDAO = new ReservationDAO();
    private final FlightDAO flightDAO = new FlightDAO();
    private final SeatDAO seatDAO = new SeatDAO();
    public static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);
    public List<User> getAllCustomers(){return userDAO.getAllCustomers();}
    public List<Flight> getAllFlights(){return flightDAO.getAllFlights();}
    public List<Reservation> getAllReservations(){return reservationDAO.getAllReservations();}
    public List<Seat> getSeatsForFlight(int id) throws java.sql.SQLException{return seatDAO.getSeatsForFlight(id);}
    private boolean valid(String s,int max){return s!=null&&!s.isBlank()&&s.length()<=max;}
    private LocalDate date(String s){LocalDate d=LocalDate.parse(s,DATE);if(d.isAfter(LocalDate.now())||d.getYear()<1000)throw new IllegalArgumentException("Invalid birth date.");return d;}
    public String saveCustomer(User existing,String first,String last,String username,String password,String email,String address,String dob){
        if(existing!=null&&password.isEmpty())password=existing.getPassword();
        if(!valid(first,50)||!valid(last,50)||!valid(username,50)||!valid(password,255)||!valid(email,100)||!valid(address,255)||!email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+"))return "Enter all required fields, a valid email and valid field lengths.";
        try{LocalDate d=date(dob);if(existing==null)userDAO.addCustomer(first,last,username,password,email,address,d);else{User u=new User(existing.getUserID(),username,password,first,last,email,"CUSTOMER");u.setAddress(address);u.setDateOfBirth(dob);userDAO.updateCustomerProfile(u);}return null;}catch(Exception e){return "Could not save customer: "+e.getMessage();}
    }
    public String deleteUser(int id){try{reservationDAO.cancelAllReservationsForUser(id);userDAO.deleteUser(id);return null;}catch(Exception e){return "Could not delete customer: "+e.getMessage();}}
    public String modifyReservation(Reservation r,String first,String last,String dob,String status,Seat seat){
        if(!valid(first,30)||!valid(last,30))return "Passenger names are required (maximum 30 characters).";
        try{date(dob);reservationDAO.modifyReservation(r,first,last,dob,status,seat);return null;}catch(Exception e){return "Could not modify reservation: "+e.getMessage();}
    }
    public String cancelReservation(Reservation r){return reservationDAO.cancelReservation(r)?null:"Could not cancel reservation.";}
}
