package Spring_boot.hotel;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public Booking addBooking(Booking newBooking) {
        if (newBooking.getRoomNumber() < 1 || newBooking.getRoomNumber() > 9) {
            throw new IllegalArgumentException("Room number must be between 1 and 9");
        }

        boolean exists = bookings.stream().anyMatch(b ->
                b.getRoomNumber() == newBooking.getRoomNumber() &&
                        b.getBookingDate().equals(newBooking.getBookingDate())
        );

        if (exists) {
            throw new IllegalStateException("Room already booked for this date");
        }

        bookings.add(newBooking);
        return newBooking;
    }
}
