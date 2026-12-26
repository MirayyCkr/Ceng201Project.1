public class SeatQueue {
    class Node{// kuyruktaki müşrelerin temsili için oluşturulan node class ı
        SeatRequest data;
        Node next;
        Node(SeatRequest data){
            this.data =data;
            this.next=null;
        }
    }


    int count = 0;
    public SeatQueue(){
        front = null;
        rear =null;
    }
    Node front; // kuyruktaki ilk kişi
    Node rear; // kuyruktaki son kişi
    public void enqueue(SeatRequest request){//kuyruğa müşteri ekleme
        Node newNode = new   Node(request);
        if(front== null){
            front= newNode;
            rear=newNode;

        }else{
            rear.next = newNode;
            rear= newNode;

        }
        count++;
    }
    public SeatRequest dequeue(){ // kuyruktan müşteri çıkarma
        if(front==null){
            System.out.println("queue is empty!!");
            return null;
        }
        SeatRequest  removedRequest = front.data;
        front = front.next;
        if (front== null){
            rear = null;

        }
        count--;
        return removedRequest;

    }
    public int size(){
        return count;
    }
    public void printQueue(){
        Node current = front;
        if(front == null){ //kuyrukta müşteri yoktur
            System.out.println("queue is empty");
            return;
        }
        while(current!= null){
            current.data.displayRequest();
            current= current.next;

        }
    }
}
