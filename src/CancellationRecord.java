public class CancellationRecord {
    int ticketId; // iptal edilen biletlerin id'si
    String customerName; // iptal eden müşterilerin adı
    long cancellationTime; //iptal edilme zamanı


    // constructor her seferinde yeni bir iptal oluşturur.
    public CancellationRecord(int ticketId,String customerName, long cancellationTime){
        this.ticketId = ticketId;
        this.cancellationTime= cancellationTime;
        this.customerName = customerName;

    }

    // iptal işlemini ekrana yazdırır.
    public void displayRecord(){
        System.out.println(" ticket Id : " + ticketId);
        System.out.println("Customer NAME : "+customerName);
        System.out.println(" Cancellation Time ! = "+cancellationTime );
    }
}
