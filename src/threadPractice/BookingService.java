package threadPractice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookingService {

    public Movie movie;

    public BookingService(Movie movie) {
        this.movie = movie;
    }

    public void bookSeat(String userName, int seatToBeBooked) {
        movie.bookSeat(userName, seatToBeBooked);
    }

    public static void main(String[] args) {
        Movie movie = new Movie("Tiger abhi jinda hei");

        ExecutorService executorService = Executors.newFixedThreadPool(5);

        BookingService service = new BookingService(movie);
        Runnable runnable1 = () -> service.bookSeat("Mehul", 2);
        Runnable runnable2 = () -> service.bookSeat("akshay", 3);
        Runnable runnable3 = () -> service.bookSeat("minal", 4);
        Runnable runnable4 = () -> service.bookSeat("mahesh", 4);

        executorService.submit(runnable1);
        executorService.submit(runnable2);
        executorService.submit(runnable3);
        executorService.submit(runnable4);
        executorService.shutdown();


    }
}
