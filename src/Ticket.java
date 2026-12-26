public class Ticket {
    int ticketId;
    String customerName;
    String movieName;
    String seatNumber;
    String showTime;
    public Ticket(int ticketId,String customerName,String movieName,String seatNumber,String showTime){
        this.movieName=movieName;
      this.customerName=customerName;
      this.ticketId=ticketId;
      this.seatNumber=seatNumber;
      this.showTime = showTime;

    }
    public void displayTicket(){
        System.out.println("ticket ID: " + ticketId);
        System.out.println("Movie : "+ movieName);
        System.out.println("customer:"+ customerName);
        System.out.println("seat:"+seatNumber);
        System.out.println("shot time :"+ showTime);
        System.out.println("----------------------");
    }
}
