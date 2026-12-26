public class CinemaSystem {
    TicketList ticketList;
    SeatQueue seatQueue;
    CancellationStack cancellationStack;




    public CinemaSystem(){
        ticketList = new TicketList();
        seatQueue =new SeatQueue();
        cancellationStack= new CancellationStack();
    }
    public void addTicket(Ticket ticket){
        ticketList.addTicket(ticket);
    }
    public void addSeatRequest(SeatRequest request){
        seatQueue.enqueue(request);
    }
    public void addCancellationRecord(CancellationRecord record){
        cancellationStack.push(record);

    }
        public void processWaitingCustomer(){
        SeatRequest request= seatQueue.dequeue();
        if( request!= null){
            System.out.println("processed waiting customer : ");
            request.displayRequest();
        }

        }
        public void printTickets(){
            System.out.println("active tickets.");
            ticketList.printList();
        }

        public void printWaitingQueue(){
            System.out.println("waiting queue:");
            seatQueue.printQueue();
        }
     public void printCancellationStack(){ // creative kısım iptal edilen biletleri bulup geri döndürme
         System.out.println("cancellation records:");
         cancellationStack.printStack();
     }
     public void cancelTicket(int id,long time){
        Ticket t = ticketList.findTicket(id);
        if(t ==null){
            System.out.println("ticket not found..");
            return;
        }
        ticketList.removeTicket(id);
        cancellationStack.push(new CancellationRecord(t.ticketId,t.customerName,time));
         System.out.println("ticket cancelled:"+ id);
     }
        public void sortTicketByShowTime(){
        int count = 0;
        TicketList.Node current = ticketList.head;
        while(current != null){
            count++;
            current = current.next;
        }
        if(count== 0){
            System.out.println("there are no tickets to sort!!");
            return;
        }
        Ticket [] tickets = new Ticket[count];
        current = ticketList.head;
        int index = 0;
        while(current != null){
            tickets[index] = current.data;
            index++;
            current = current.next;
        }
for( int i = 0 ; i <count-1;i++ ){ // bubble sort
    for(int j =0; j<count-i-1; j++){
      String [] First =tickets[j].showTime.split("\\."); // ilk biletin saatini ayırıyoruz
      String [] Second=tickets[j+1].showTime.split("\\."); // ikinci biletin saatini ayırıyoruz
      int hour1 = Integer.parseInt(First[0]);
      int minute1 = Integer.parseInt(First[1]);



      int hour2=Integer.parseInt(Second[0]);
      int minute2 = Integer.parseInt(Second[1]);

// önce saatleri,eşitse dakikaları karşılaştırrız
      if(hour1>hour2 || (hour1 == hour2 && minute1> minute2) ) {
          Ticket tic = tickets[j];
          tickets[j] = tickets[j + 1];
          tickets[j + 1] = tic;
        }
      }
    }
        System.out.println("tickets sorted by show time!");
      for(Ticket t: tickets){
          t.displayTicket();


    }
}







}
