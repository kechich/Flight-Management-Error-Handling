package h08;

import h08.Exceptions.FlightNotFoundException;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Main entry point in executing the program.
 */
public class Main {
    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        // 1 test
        Airport airport1 = new Airport("FRA", 2);
        Airport airport2 = new Airport("MUC", 2);

        // 2 test
        Flight flight1 = new Flight("LH123", "FRA", "MUC", LocalDateTime.of(2025, 1, 20, 10, 0), 2);
        Flight flight2 = new Flight("LH124", "MUC", "FRA", LocalDateTime.of(2025, 1, 20, 14, 0), 3);
        Flight flight3 = new Flight("LH125", "FRA", "MUC", LocalDateTime.of(2025, 1, 20, 14, 0), 3);


        // 3 test
        airport1.addFlight(flight1, true);
        airport2.addFlight(flight2, true);
        airport2.addFlight(flight3, false);

        // 4 test
        FlightManagement flightManagement = new FlightManagement(2);
        flightManagement.addAirport(airport1);
        flightManagement.addAirport(airport2);

        // 5 test
        Passenger passenger1 = new Passenger("Max", "Mustermann", LocalDate.of(1990, 6, 15));
        Passenger passenger2 = new Passenger("Anna", "Schmidt", LocalDate.of(1985, 8, 25));
        // 6 test
        BookingManagement bookingManagement = new BookingManagement(2, flightManagement);
        try{
            bookingManagement.createBooking("B001", "LH123", passenger1.getPassengerID());
            bookingManagement.createBooking("B002", "LH124", passenger2.getPassengerID());
        }catch (FlightNotFoundException exc){
            System.out.println("LOL not found : " + exc.getMessage());
        }
        // 7 test
        System.out.println(bookingManagement.getBooking("B001").viewBooking());
        System.out.println(bookingManagement.getBooking("B002").viewBooking());
        // 8 test
        try {
            flight1.bookSeat();
            flight1.bookSeat();
            flight1.bookSeat(); // NoSeatsAvailableException expected
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        // 9 test
        bookingManagement.cancelBooking("B001");
        bookingManagement.cancelBooking("B001"); // BookingAlreadyCancelledException expected
        bookingManagement.cancelBooking("B003"); // BookingNotFoundException expected

        // 10 test
        try {
            bookingManagement.getBooking("B003"); // BookingNotFoundException expected
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        // 11 test
        try {
            airport1.removeFlight("LH123", true);
            airport1.removeFlight("LH123", true); // FlightNotFoundException expected
        } catch (FlightNotFoundException e) {
            System.out.println(e.getMessage());
        }
        // 12 test
        for (Flight flight : airport1.getAllDepartingFlights()) {
            System.out.println(flight);
        }
        // 13 test
        try {
            airport1.getFlight("LH125", true); // FlightNotFoundException expected
        } catch (Exception e) {
            System.out.println(e.getMessage());}



    }
}
