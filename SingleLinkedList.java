public class SingleLinkedList {
    
    Node head;

    public Node getHead() {
        return head;
    }

    public void insertFrist(int value) {
        Node n = new Node(value);
        n.next = head;
        head = n;
    }

    public void append(int value) {
        if (head == null) {
            insertFrist(value);
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(value);
        }
    }

    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }


    // هنبحث عن كونتاكت معين لو موجود ولا لأ
    public boolean contains(int value) { 
        Node current = head;
        while (current != null) {
            if (current.data == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }


    public boolean delete(int value) {
        if (head == null) {
            return false;
        }

        if (head.data == value) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data == value) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }
}