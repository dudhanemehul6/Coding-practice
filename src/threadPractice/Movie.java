package threadPractice;

import java.util.concurrent.Executors;

public class Movie {

    public String movieName;
    public int totalAvailableSeats = 10;

    public Movie(String movieName) {
        this.movieName = movieName;
    }

    public synchronized void bookSeat(String userName, int seatToBeBooked) {
        if(seatToBeBooked<=totalAvailableSeats) {
            System.out.println(userName + ":" + "we have booked ticket successfully");
            totalAvailableSeats = totalAvailableSeats - seatToBeBooked;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println(userName+": Not enogh seats are available to book. No of available seats :"+totalAvailableSeats);
        }
    }
}
