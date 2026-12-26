public class Main1 {
    public static void main(String[] args) {
        System.out.println("---------------- TASK 1 TICKET List--------------");
        TicketList list = new TicketList();
        list.addTicket(new Ticket(1,"uzay","güneşi gördüm","A3","20.00"));
        list.addTicket(new Ticket(13,"sezen","babam ve oğlum","B1","19.00"));
        list.addTicket(new Ticket(21,"yıldız","abim","D5","21.30"));
        list.addTicket(new Ticket(17,"sertab","gece","A2","23.00"));
        list.addTicket(new Ticket(51,"nil","annem","B3","19.30"));

    list.removeTicket(13);
    Ticket found= list.findTicket(17);
    if(found!= null){
        System.out.println("ticket found:");
        found.displayTicket();
    }else{
        System.out.println("ticket not found!!");
    }
        System.out.println("final Ticket List :");
    list.printList();


    // TASK 2- SEAT QUEUE
    //----------------------------------------
        System.out.println("--------------- TASK 2 Seat QUEUE------------------");
  SeatQueue queue = new SeatQueue();

queue.enqueue(new SeatRequest(30, "neşeli günler",4000));
     queue.enqueue(new SeatRequest(42,"harry potter",5000));
queue.enqueue(new SeatRequest(56,"hobbit",6000));
  queue.enqueue(new SeatRequest(13,"babam ve oğlum",1001));
  queue.enqueue(new SeatRequest(1,"güneşi gördüm",2000));
  queue.enqueue(new SeatRequest(17,"gece",1010));
  queue.enqueue(new SeatRequest(51,"annem",2020));
  queue.enqueue(new SeatRequest(21,"abim",3000));

  for(int i = 0; i<3; i++){ // 3 müşteriyi kuyruktan çıkarır.
      SeatRequest removed = queue.dequeue();
      if(removed != null){
          System.out.println("removed customer:");
          removed.displayRequest();
      }
  }
//kalan müşteri sayısını yazdırır.
        System.out.println("Remaining customers:"+queue.size());
  queue.printQueue();
  // kalan müşterileri yazdırır.


// TASK 3 - Cancelled Tıcket STACK


        System.out.println("------------- Task 3 Cancellation STACK----------------------");
        CancellationStack cancellationStack = new CancellationStack();

        // 5 iptal kaydı oluşturup stack 'e atıyoruz.
        cancellationStack.push( new CancellationRecord(1,"uzay",1001));
        cancellationStack.push(new CancellationRecord(13,"sezen",2000));
        cancellationStack.push(new CancellationRecord(21,"yıldız",1010));
        cancellationStack.push(new CancellationRecord(17,"seratb",2020));
cancellationStack.push(new CancellationRecord(51,"nil",3000));
        System.out.println("TOP record :");
        CancellationRecord topRecord = cancellationStack.peek();
        if(topRecord != null){
         topRecord.displayRecord();
        }
        System.out.println("removing two records:"); // stack'tan 2 kayıt çıkarılır.
        cancellationStack.pop();
        cancellationStack.pop();
        System.out.println("remaining cancellation records:");
        cancellationStack.printStack(); // kalan 3 iptal kaydını yazdırır



        // task 4
        System.out.println("-------------- task 4 cinema system---------------");
        CinemaSystem cinema = new CinemaSystem();
        String [] times ={ "21.00","14.30","19.00","10.15","23.00","12.00","17.45","09.30","20.15","16.00"};
        for(int i = 0;i<10;i++){
            cinema.addTicket(new Ticket((i+1),"customer"+(i+1),"gece","A"+(i+1),times[i]));
        }
for(int i=1; i<= 5;i++){
    cinema.addSeatRequest(new SeatRequest(100+i ,"gece",1000+i));
}
cinema.addCancellationRecord(new CancellationRecord(11,"nil",3000));
cinema.addCancellationRecord(new CancellationRecord(12,"sezen",3001));
for (int i=0;i<4;  i++){
    cinema.processWaitingCustomer();
}

cinema.printTickets();
cinema.printWaitingQueue();


cinema.printCancellationStack();

cinema.sortTicketByShowTime();

        System.out.println("------------ Cancel TICKET------------");
        cinema.cancelTicket(3,System.currentTimeMillis());
        cinema.printTickets();
        cinema.printCancellationStack();













    }

}
