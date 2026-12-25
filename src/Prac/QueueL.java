class Node{
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class Queue{
    Node front = null;
    Node rear = null;

    void enQueue(int data){
        Node n = new Node(data);
        if(rear == null){
            rear = front = n;
            return;
        }
        rear.next = n;
        rear = n;
    }
    void deQueue(){
        if(front == null){
            System.out.println("Queue is Empty, Cannot deQueue");
            return;
        }
        Node temp = front;
        System.out.println();
        front = front.next;
    }
    void display(){
        Node temp = front;
        while(temp != null){
            System.out.print(temp.data+ "->");
            temp = temp.next;
        }
        System.out.println();
    }


    void peek(){
        if(front == null){
            System.out.println("Queue is Empty, Cannot PEEK!");
            return;
        }
        System.out.println(front.data);
    }

    void isEmpty(){
        if(front==null){
            System.out.println("True");
            return;
        }
        System.out.println("False");
    }
}
public class QueueL {
    public static void main(String args[]){
        Queue q = new Queue();
        q.enQueue(10);
        q.enQueue(20);
        q.enQueue(30);
        q.enQueue(40);
        q.enQueue(50);
        q.display();
        q.deQueue();
        q.deQueue();
        q.deQueue();
        q.deQueue();
        q.deQueue();
        q.peek();
        q.isEmpty();
    }
}
