public class User {

    private final int id;
    private final String username;
    private final String password;

    private SingleLinkedList contacts;
    private SingleLinkedList sent;        
    private SingleLinkedList received;     
    private stackLinkedList undoStack;    
    private LinkedListQueue favorites;    

    User next;  
    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;

        contacts = new SingleLinkedList();
        sent = new SingleLinkedList();
        received = new SingleLinkedList();
        undoStack = new stackLinkedList();
        favorites = new LinkedListQueue();
        next = null;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public SingleLinkedList getContacts() {
        return contacts;
    }

    public SingleLinkedList getSent() {
        return sent;
    }

    public SingleLinkedList getReceived() {
        return received;
    }

    public stackLinkedList getUndoStack() {
        return undoStack;
    }

    public LinkedListQueue getFavorites() {
        return favorites;
    }
}