package exceptions.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);
        Reservation book = null;


        System.out.print("Room number: ");
        int roomNumber = sc.nextInt();

        System.out.print("Check-in date (dd/MM/yyyy): ");
        LocalDate checkin = LocalDate.parse(sc.next(), fmt);

        System.out.print("Check-out date (dd/MM/yyyy): ");
        LocalDate checkout = LocalDate.parse(sc.next(), fmt);

        // TODO: Write 3 solutions to treat an exception(1 - very bad way, 2 - bad way, 3 - good way)
            // First way
        if(!checkout.isAfter(checkin)) {
            System.out.println("Error in reservation: Check-out date must be after check-in date!");

        } else {
            book = new Reservation(roomNumber, checkin, checkout);
            System.out.println("Reservation: Room "+roomNumber+", check-in: "+fmt.format(checkin)+", check-out: "+fmt.format(checkout)+", "+ book.duration()+ " nights!");

            System.out.println("Enter data to update the reservation: ");

            System.out.print("Check-in date (dd/MM/yyyy): ");
            checkin = LocalDate.parse(sc.next(), fmt);

            System.out.print("Check-out date (dd/MM/yyyy): ");
            checkout = LocalDate.parse(sc.next(), fmt);

            if(checkin.isBefore(LocalDate.now()) || checkout.isBefore(LocalDate.now())) {
                System.out.println("ERROR IN RESERVATION: Reservetion dates for update must be future dates!");
            } else if(!checkout.isAfter(checkin)) {
                System.out.println("Error in reservation: Check-out date must be after check-in date!");

            } else {
                book.updateDates(checkin, checkout);
                System.out.println("Reservation: Room "+roomNumber+", check-in: "+fmt.format(checkin)+", check-out: "+fmt.format(checkout)+", "+ book.duration()+ " nights!");
            }
        }


        sc.close();
    }
}
