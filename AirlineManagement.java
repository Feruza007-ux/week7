enum AccountStatus{
    ACTIVE,
    BLOCKED,
    ClOSED
}
enum ReservationStatus{
    REQUESTED,
    CONFIRMED,
    CANCELLED
}
enum SeatClass{
    ECONOMY,
    BUSINESS,
    FIRST_CLASS
}
enum FlightStatus{
    SCHEDULED,
    DELAYED,
    CANCELLED,
    ARRIVED
}

//ACCOUNT CLASS
class Account{
    int id;
    String password;
    AccountStatus status;

    Account(int id, String password, AccountStatus status){
        this.id = id;
        this.password = password;
        this.status = status;
    }
    void resetPassword(String newPassword){
        password = newPassword;
        System.out.println("Password changed successfully!");
    }
}

//ABSTRACT PERSON CLASS
abstract class Person{
    String name;
    String email;
    String phone;
    Account account;

    Person(String name, String email,String phone,Account account){
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.account = account;
    }
    void showPersonInfo(){
        System.out.println("Name: "+ name) ;
        System.out.println("Email: "+email);
        System.out.println("Phone: " + phone);
    }
}

//Customer

class Customer extends Person{
    String frequentFlyerNumber;

    Customer(String name, String email, String phone,Account account,String frequentFlyerNumber){
        super(name,email,phone,account);
        this.frequentFlyerNumber=frequentFlyerNumber;
    }
    void showCustomerInfo(){
        showPersonInfo();
        System.out.println("Frequent flyer number: "+ frequentFlyerNumber);
    }
}
//PASSENGER Class
class Passenger{
    String name;
    String passportNumber;

    Passenger(String name, String passportNumber){
        this.name = name;
        this.passportNumber = passportNumber;
    }
    void showPassengerInfo(){
        System.out.println("Passenger name: "+ name);
        System.out.println("Passport number: " + passportNumber);
    }
}
//AIRPORT CLASS

class Airport{
    String name;
    String code;
    String address;

    Airport(String name, String code,String address){
        System.out.println("Airport: " + name + " (" + code + ")");
        System.out.println("Address: " + address);
    }

}

//Seat class
class Seat{
    String seatNumber;
    SeatClass seatClass;

    Seat(String seatNumber, SeatClass seatClass){
        this.seatNumber = seatNumber;
        this.seatClass = seatClass;
    }
}

//Flight seat class
class FlightSeat extends Seat{
    double fare;
    FlightSeat(String seatNumber, SeatClass seatClass, double fare){
        super(seatNumber, seatClass);
        this.fare = fare;
    }
    void showSeatInfo(){
        System.out.println("Seat number: " + seatNumber);
        System.out.println("Seat Class: " + seatClass);
        System.out.println("Fare: $" + fare);
    }

}

//Aircraft class

class Aircraft{
    String name;
    String model;
    int manufacturingYear;

    Aircraft(String name,String model, int manufacturingYear){
        this.name = name;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
    }
    void showAircraftInfo(){
        System.out.println("Aircraft name: " + name);
        System.out.println("Model: " + model);
        System.out.println("Year: "+manufacturingYear);
    }
}

//Flight class
class Flight{
    String flightNumber;
    Airport departureAirport;
    Airport arrivalAirport;
    int durationInMinutes;

    Flight(String flightNumber, Airport departureAirport, Airport arrivalAirport,int durationInMinutes){
        this.flightNumber = flightNumber;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.durationInMinutes = durationInMinutes;
    }
    void showFlightInfo(){
        System.out.println("Filght number: " + flightNumber);
        System.out.println("From: "+departureAirport.name);
        System.out.println("To: "+arrivalAirport.name);
        System.out.println("Duration: "+durationInMinutes+" minutes");
    }
}

// flight instance class


class FlightInstance{
    String departureTime;
    String gate;
    String status;
    Aircraft aircraft;
    Flight flight;

    FlightInstance(String departureTime, String gate, FlightStatus status, Aircraft aircraft, Flight flight){
        this.departureTime = departureTime;
        this.gate = gate;
        //this.status = status;
        this.aircraft = aircraft;
        this.flight = flight;


    }
    void cancel(){
        status = String.valueOf(FlightStatus.CANCELLED);
        System.out.println("Flight instance has been cancelled.");
    }
    void updateStatus(String newStatus){ //changed here
        status = newStatus;
        System.out.println("Flight status updated to: " + status);

    }
    void showFlightInfo(){
        System.out.println("Departure time: " + departureTime);
        System.out.println("Gate: " + gate);
        System.out.println("Status: " + status);
        System.out.println("Aircraft: "  + aircraft.name);
        System.out.println("Flight Number: " + flight.flightNumber);
    }
}
// Reservation class
class FlightReservation{
    String reservationNumber;
    Passenger passenger;
    FlightInstance flightInstance;
    FlightSeat seat;
    ReservationStatus status;

    FlightReservation(String reservationNumber, Passenger passenger, FlightInstance flightInstance, FlightSeat seat) {
        this.reservationNumber = reservationNumber;
        this.passenger = passenger;
        this.flightInstance = flightInstance;
        this.seat = seat;
        this.status = ReservationStatus.REQUESTED;
    }
    void confirmReservation() {
        status = ReservationStatus.CONFIRMED;
        System.out.println("Reservation confirmed.");
    }

    void cancelReservation() {
        status = ReservationStatus.CANCELLED;
        System.out.println("Reservation cancelled.");
    }

    void showReservationDetails() {
        System.out.println("Reservation Number: " + reservationNumber);
        System.out.println("Passenger: " + passenger.name);
        System.out.println("Flight: " + flightInstance.flight.flightNumber);
        System.out.println("Seat: " + seat.seatNumber);
        System.out.println("Status: " + status);
    }




}
// payment class

class Payment {
    void makeTransaction() {
        System.out.println("Payment is processing...");
    }
}

class CreditCardTransaction extends Payment {
    @Override
    void makeTransaction() {
        System.out.println("Payment done by Credit Card.");
    }
}


class CashTransaction extends Payment {
    @Override
    void makeTransaction() {
        System.out.println("Payment done by Cash.");
    }
}

class CheckTransaction extends Payment {
    @Override
    void makeTransaction() {
        System.out.println("Payment done by Check.");
    }
}

//notification class
class Notification {
    void send() {
        System.out.println("Sending notification...");
    }
}

class EmailNotification extends Notification {
    @Override
    void send() {
        System.out.println("Sending Email Notification.");
    }
}

class SmsNotification extends Notification {
    @Override
    void send() {
        System.out.println("Sending SMS Notification.");
    }
}

class PostalNotification extends Notification {
    @Override
    void send() {
        System.out.println("Sending Postal Notification.");
    }
}

public class AirlineManagement {
    public static void main(String[] args) {

        Account acc1 = new Account(1, "12345", AccountStatus.ACTIVE);

        // create customer
        Customer customer1 = new Customer(
                "Ali",
                "ali@gmail.com",
                "+998901234567",
                acc1,
                "FF1001"
        );

        Passenger passenger1 = new Passenger("Ali", "AB123456");

        Airport airport1 = new Airport("Tashkent International Airport", "TAS", "Tashkent, Uzbekistan");
        Airport airport2 = new Airport("Istanbul Airport", "IST", "Istanbul, Turkey");

        Aircraft aircraft1 = new Aircraft("Boeing Plane", "Boeing 787", 2020);


        Flight flight1 = new Flight("HY101", airport1, airport2, 320);

        FlightSeat seat1 = new FlightSeat("12A", SeatClass.ECONOMY, 250.0);


        FlightInstance instance1 = new FlightInstance(
                "2025-03-20 10:00 AM",
                "Gate 5",
                FlightStatus.SCHEDULED,
                aircraft1,
                flight1
        );


        FlightReservation reservation1 = new FlightReservation(
                "R001",
                passenger1,
                instance1,
                seat1
        );


        reservation1.confirmReservation();



        customer1.showCustomerInfo();
        aircraft1.showAircraftInfo();
        flight1.showFlightInfo();
        seat1.showSeatInfo();
        reservation1.showReservationDetails();

        Payment p1 = new CreditCardTransaction();
        Payment p2 = new CashTransaction();
        Payment p3 = new CheckTransaction();

        p1.makeTransaction();
        p2.makeTransaction();
        p3.makeTransaction();

        Notification n1 = new EmailNotification();
        Notification n2 = new SmsNotification();
        Notification n3 = new PostalNotification();
        n1.send();
        n2.send();
        n3.send();

        reservation1.cancelReservation();
        reservation1.showReservationDetails();
    }

}

