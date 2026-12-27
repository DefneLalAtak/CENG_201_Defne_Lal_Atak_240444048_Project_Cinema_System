public class Ticket {

    // Ticket information
    int ticketId;
    String customerName;
    String movieName;
    String seatNumber;
    String showTime;

    // Create a ticket
    public Ticket(int ticketId, String customerName,
                  String movieName, String seatNumber,
                  String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }

    // Show ticket information
    public String toString() {
        return ticketId + " " + customerName +  " "
                + movieName + " " + seatNumber + " "
                + showTime;
    }
}


