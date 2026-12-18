public class LinkedListQueue {

    private Node front, rear;

    public LinkedListQueue() {
        this.front = this.rear = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public Node getFront() {
        return front;
    }

    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("under floow");
            return -100;
        }
        int value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        return value;
    }

    public boolean contains(int value) {
        Node current = front;
        while (current != null) {
            if (current.data == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean remove(int value) { // ال فانكشن دي ف حاله معينه لو مثلا 
        if (front == null) {      // ساره حطت رساله و بعدين حبت تحذفها قبل ما تبعتها ف لازم نقدر نحذف الرساله دي من ال queue
            return false;
        }

        if (front.data == value) {
            dequeue();
            return true;
        }

        Node current = front;
        while (current.next != null) {
            if (current.next.data == value) {
                if (current.next == rear) {
                    rear = current;
                }
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }
}