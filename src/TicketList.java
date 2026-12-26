public class TicketList {
    class Node{
        Ticket data;
        Node next;
        Node(Ticket data){
            this.data=data;
            this.next=null;
        }
    }
    Node head;
     public void addTicket(Ticket t){
         //eklenen her yeni kişi için yeni bir node oluşturulur.
         Node newNode=new Node(t);
         if(head== null){// henüz kimse yoktur
             head= newNode;//eklenen veri listenin başı olur
         }else{
             Node current=head;// döngğ içerisinde başı kaybetmemek için head geçici bir değişkene atanır
             while(current.next != null){
                 current = current.next;

             }
             current.next=newNode;// sona yeni eleman eklenir
         }
     }

    public void removeTicket (int id ){
         if(head == null){
             System.out.println("list is emptyy");
             return;
         }
         if(head.data.ticketId == id){
             head=head.next;// eğer silinmek istenen veri head e eşitse bir ilerletilir
             return;

         }
         Node current=head;// eğer baş(head) değilse geçici değişken ile gezinti yapılır
         while(current.next != null){
             if ( current.next.data.ticketId ==id){
                 current.next = current.next.next;
                 return;

             }
             current = current.next;
         }
        System.out.println("ticket not found..");



    }
    public Ticket findTicket(int id){
         Node current = head;// yine arama yapmak için değişkne atanır
         while(current!=null){
             if(current.data.ticketId==id){
                 return current.data;

             }
             current=current.next;// eğer eşleşme yok ise bir sonraki düğüme geçer gizli else bloğu

         }
         return null;

    }public void printList(){
         Node current = head;
         if(current==null){
             System.out.println("no tickets available.");
             return ;

         }
         while(current!= null){
             current.data.displayTicket();
             current = current.next;
         }
    }






















}
