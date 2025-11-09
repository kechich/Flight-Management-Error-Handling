package h08;

import h08.Exceptions.*;

import java.util.Arrays;

/**
 * Represents a booking management. A booking management oversees booking operations, ensuring validity and handling duplicates.
 */
public class BookingManagement {

    /**
     * The bookings to be managed.
     */
    private Booking[] bookings;

    /**
     * The current number of bookings.
     */
    private int size;

    /**
     * The flight management for the bookings.
     */
    private FlightManagement flightManagement;

    /**
     * Constructs a new booking management with the specified initial capacity and flight management.
     *
     * @param initialCapacity  the initial number of bookings that can be managed
     * @param flightManagement the flight management for the bookings
     */
    public BookingManagement(int initialCapacity, FlightManagement flightManagement) {
        this.bookings = new Booking[initialCapacity];
        this.size = 0;
        this.flightManagement = flightManagement;
    }

    /**
     * Creates a booking.
     *
     * @param bookingId    the booking ID of the booking
     * @param flightNumber the flight number of the booking
     * @param passengerId  the passenger ID of the booking
     */
    public void createBooking(String bookingId, String flightNumber, String passengerId) throws FlightNotFoundException {
        //TODO H8.5.5
        try {
            validateAndCheckBooking(bookingId,flightNumber,passengerId);
            Flight flight= flightManagement.getFlight(flightNumber);
            if (flight==null){
                throw new FlightNotFoundException("Flight not found: "+ flightNumber);
            }
            try {
                flight.bookSeat();
            }catch (NoSeatsAvailableException e){}

            if (bookings.length==size){
                bookings= Arrays.copyOf(bookings, size*2);
            }
            bookings[size]=new Booking(bookingId, flightNumber, passengerId);
            size++;

        }catch (DuplicateBookingException e){
            System.err.println("Booking already exists: "+ bookingId);
        }
        catch (InvalidBookingException e1){
            System.err.println("Invalid booking details: "+ e1.getMessage());
        }
        catch (Exception e) {
            System.err.println("Unexpected error while creating booking: " + e.getMessage());
        }

    }

    /**
     * Validates the booking details and checks for duplicates.
     *
     * @param bookingId    the booking ID of the booking
     * @param flightNumber the flight number of the booking
     * @param passengerId  the passenger ID of the booking
     * @throws InvalidBookingException if the booking details are invalid
     * @throws DuplicateBookingException if the booking ID is already in use
     */
    private void validateAndCheckBooking(String bookingId, String flightNumber, String passengerId) throws InvalidBookingException, DuplicateBookingException {
        //TODO H8.5.2
        if (bookingId == null || bookingId.isEmpty() ||
            passengerId == null || passengerId.isEmpty() ||
            flightNumber == null || flightNumber.isEmpty()){
                throw new InvalidBookingException( "Invalid booking details provided.");
        }
        for (int i=0; i<size; i++) {
            if (bookings[i].getBookingId().equals(bookingId)) {
                throw new DuplicateBookingException( "A booking with this ID already exists.");
            }
        }
    }

    /**
     * Searches for a booking by booking ID.
     *
     * @param bookingId the booking ID of the booking
     * @return the booking with the specified booking ID
     * @throws BookingNotFoundException if the booking ist not found
     */
    private Booking searchBooking(String bookingId) throws BookingNotFoundException {
        //TODO H8.5.3
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(bookingId)) {
                return booking;
            }
        }
        throw new BookingNotFoundException("Booking not found: "+bookingId);
    }

    /**
     * Returns a booking by booking ID.
     *
     * @param bookingId the booking ID of the booking
     * @return the booking with the specified booking ID
     */
    public Booking getBooking(String bookingId) {
        //TODO H8.5.3
        try {
            return searchBooking(bookingId);
        } catch (BookingNotFoundException e) {
            System.err.println("Error retrieving booking: " + e.getMessage());
            return null;
        }
    }

    /**
     * Cancels a booking by booking ID.
     *
     * @param bookingId the booking ID of the booking
     */
    public void cancelBooking(String bookingId) {
        //TODO H8.5.4
    try {
        Booking booking = searchBooking(bookingId);
        booking.cancelBooking();
        System.out.println("Booking cancelled successfully: " + bookingId);
    } catch (BookingAlreadyCancelledException e) {
        System.err.println("Already cancelled booking: " + bookingId);
    }catch (BookingNotFoundException e1){
        System.err.println("Error canceling booking: " + e1.getMessage());
    }
    }
}
