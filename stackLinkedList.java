public class stackLinkedList {
/*

User  كل يوزر عنده undoStack = new stackLinkedList().
SarahaSystem.sendMessage: push(رقم الرسالة) كل ما نبعت رسالة.
SarahaSystem.undoLastMessage: isEmpty() ثم pop().


تماممممممم

*/
    private Node top;

    public stackLinkedList() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println(" stack underflow");
            return -1;
        } else {
            int poppedvalue = top.data;
            top = top.next;
            return poppedvalue;
        }
    }
}