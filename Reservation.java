import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private Integer roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Reservation(Integer roomNumber, LocalDate checkIn, LocalDate checkOut) {
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Integer getRoomNumber() { return roomNumber; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }

    public long duration() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    public void updateDates(LocalDate newCheckIn, LocalDate newCheckOut) {
        LocalDate today = LocalDate.now();

        // Datas FUTURAS (estritamente após hoje)
        if (!newCheckIn.isAfter(today) || !newCheckOut.isAfter(today)) {
            throw new IllegalArgumentException("Reservation dates for update must be future dates");
        }
        if (!newCheckOut.isAfter(newCheckIn)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }

        this.checkIn = newCheckIn;
        this.checkOut = newCheckOut;
    }

    @Override
    public String toString() {
        return "Reservation: Room " + roomNumber
                + ", check-in: " + checkIn.format(FMT)
                + ", check-out: " + checkOut.format(FMT)
                + ", " + duration() + " nights";
    }
}

