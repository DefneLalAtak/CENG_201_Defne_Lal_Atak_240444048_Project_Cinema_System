public class SeatRequest {

    // Request information
    int customerId;
    String movieName;
    long requestTime;

    // Create a request
    public SeatRequest(int customerId, String movieName,
                       long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }

    // Show request information
    public String toString() {
        return customerId + " " + movieName + " "
                + requestTime;
    }
}


