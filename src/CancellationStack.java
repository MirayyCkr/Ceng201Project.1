public class CancellationStack {
    class Node{ // her elemanı temsil eden node class'ı
        CancellationRecord data ;
        Node next;

        Node(CancellationRecord data){ // constructor.
            this.data= data;
            this.next = null;

        }
    }
    Node top;
    public void push(CancellationRecord record){ // stack'a yeni kayıt ekleme
        Node newNode = new Node(record);
        newNode.next = top ;
        top = newNode ;
    }

    public CancellationRecord pop(){ // stack'ın en üsttekindeki kaydı çıkarma
        if(top == null){
            System.out.println("Stack is empty !!");
            return null;
        }
        CancellationRecord removedRecord = top.data; // en üstteki kayıt geçici olarak saklanır
        top = top.next; // top'u bir alttaki düğüme taşır
        return removedRecord;
    }
    public CancellationRecord peek(){
        if(top == null){
            System.out.println("stack is empty.");
            return null;

        }
        return top.data;
    }
    public void printStack(){ // stack'taki tüm kayıtları yazdırma
        Node current = top;
        if(top== null){
            System.out.println("stack is empty!");
            return;
        }
        while( current != null){
            current.data.displayRecord();
            current=current.next;
        }
    }
}
