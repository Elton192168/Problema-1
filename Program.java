import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            System.out.print("Room number: ");
            int room = sc.nextInt();
            sc.nextLine(); // limpa quebra de linha

            System.out.print("Check-in date (dd/MM/yyyy): ");
            String sIn = sc.nextLine();
            LocalDate checkIn = LocalDate.parse(sIn, fmt);

            System.out.print("Check-out date (dd/MM/yyyy): ");
            String sOut = sc.nextLine();
            LocalDate checkOut = LocalDate.parse(sOut, fmt);

            // Criação da reserva (valida check-out > check-in)
            Reservation reservation = new Reservation(room, checkIn, checkOut);
            System.out.println(reservation);

            // Atualização
            System.out.println("Enter data to update the reservation:");
            System.out.print("Check-in date (dd/MM/yyyy): ");
            String sNewIn = sc.nextLine();
            LocalDate newCheckIn = LocalDate.parse(sNewIn, fmt);

            System.out.print("Check-out date (dd/MM/yyyy): ");
            String sNewOut = sc.nextLine();
            LocalDate newCheckOut = LocalDate.parse(sNewOut, fmt);

            try {
                reservation.updateDates(newCheckIn, newCheckOut);
                System.out.println(reservation);
            } catch (IllegalArgumentException e) {
                System.out.println("Error in reservation: " + e.getMessage());
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format");
        } catch (IllegalArgumentException e) {
            System.out.println("Error in reservation: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
