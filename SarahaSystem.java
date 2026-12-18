
public class SarahaSystem {

    User usersHead;
    User usersTail;
    Message messagesHead;
    Message messagesTail;

    private int nextUserId = 1;
    private int nextMessageId = 1;

    public User getUserById(int id) {
        User u = usersHead;
        while (u != null) {
            if (u.getId() == id) {
                return u;
            }
            u = u.next;
        }
        return null;
    }


    public User getUserByName(String name) {
        User u = usersHead;
        while (u != null) {
            if (u.getUsername().equals(name)) {
                return u;
            }
            u = u.next;
        }
        return null; 
    }


    public Message getMessageById(int id) {
        Message m = messagesHead;
        while (m != null) {
            if (m.getId() == id) {
                return m;
            }
            m = m.next;
        }
        return null;
    }


    private void addUserToList(User user) {
        if (usersHead == null) {
            usersHead = user;
            usersTail = user;
        } else {
            usersTail.next = user;
            usersTail = user;
        }
    }


    private void addMessageToList(Message message) {
        if (messagesHead == null) {
            messagesHead = message;
            messagesTail = message;
        } else {
            messagesTail.next = message;
            messagesTail = message;
        }
    }



    private void removeMessageFromList(int id) {
        if (messagesHead == null) {
            return;
        }

        if (messagesHead.getId() == id) {
            messagesHead = messagesHead.next;
            if (messagesHead == null) {
                messagesTail = null;
            }
            return;
        }

        Message current = messagesHead;
        while (current.next != null) {
            if (current.next.getId() == id) {
                if (current.next == messagesTail) {
                    messagesTail = current;
                }
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }



    private boolean hasReceivedFrom(User user, int senderId) {
        Node node = user.getReceived().getHead();
        while (node != null) {
            Message m = getMessageById(node.data);
            if (m != null && m.getSenderId() == senderId) {
                return true;
            }
            node = node.next;
        }
        return false;
    }



    private int messageCount(User user, int contactId) {
        int count = 0;

        Node node = user.getSent().getHead();
        while (node != null) {
            Message m = getMessageById(node.data);
            if (m != null && m.getReceiverId() == contactId) {
                count++;
            }
            node = node.next;
        }


        node = user.getReceived().getHead();
        while (node != null) {
            Message m = getMessageById(node.data);
            if (m != null && m.getSenderId() == contactId) {
                count++;
            }
            node = node.next;
        }
        return count;
    }

  

    private void printMessage(Message m, boolean showSender) {
        if (showSender) {
            System.out.println("[msg " + m.getId() + "] From " + m.getSenderId() + ": " + m.getContent());
        } else {
            System.out.println("[msg " + m.getId() + "] To " + m.getReceiverId() + ": " + m.getContent());
        }
    }

    private void printMessages(Node node, boolean showSender) {
        boolean found = false;
        while (node != null) {
            Message m = getMessageById(node.data);
            if (m != null) {
                printMessage(m, showSender);
                found = true;
            }
            node = node.next;
        }
        if (!found) {
            System.out.println("No messages.");
        }
    }

   


    public boolean register(String username, String password) {
      
        if (getUserByName(username) != null) {
            System.out.println("Username mawgood kabl keda ya sa7bi!");
            return false;
        }

        User user = new User(nextUserId, username, password);
        addUserToList(user);
        nextUserId++;

        System.out.println("klo tamam ! Your ID is " + user.getId());
        return true;
    }




    public User login(String username, String password) {
        User user = getUserByName(username);

        if (user == null) {
            System.out.println("User not found Ya captin!");
            return null;
        }

        if (!user.getPassword().equals(password)) {
            System.out.println("Wrong password ya captin");
            return null;
        }

        System.out.println("Login okkkkkkkkkkkkkk");
        return user;
        
    }

    

    public boolean addContact(User user, int contactId) { 
        if (getUserById(contactId) == null) {
            System.out.println("User not found!");
            return false;
        }

        if (user.getId() == contactId) {
            System.out.println("You cannot add yourself!");
            return false;
        }

        if (user.getContacts().contains(contactId)) {
            System.out.println("Already a contact!");
            return false;
        }

        if (!hasReceivedFrom(user, contactId)) {
            System.out.println("You must receive a message from him first!");
            return false;
        }

        user.getContacts().append(contactId);
        System.out.println("Contact added successfully!");
        return true;
    }

    


    public boolean removeContact(User user, int contactId) {
        if (user.getContacts().delete(contactId)) {
            System.out.println("Contact removed successfully");
            return true;
        }

        System.out.println("&& NOT FOUND YA DAWLY &&");
        return false;
    }

    
    

    public boolean sendMessage(User sender, int receiverId, String content) {
        User receiver = getUserById(receiverId);

        if (receiver == null) {
            System.out.println("Receiver not found!");
            return false;
        }

        if (sender.getId() == receiverId) {
            System.out.println("You cannot message yourself!");
            return false;
        }


        Message message = new Message(nextMessageId, sender.getId(), receiverId, content);
        addMessageToList(message);

        sender.getSent().insertFrist(message.getId());
        receiver.getReceived().insertFrist(message.getId());
        sender.getUndoStack().push(message.getId());

        nextMessageId++;

        System.out.println("Message sent successfully! (msg " + message.getId() + ")");
        return true;
    }

    

    
    public boolean undoLastMessage(User sender) {
        if (sender.getUndoStack().isEmpty()) {
            System.out.println("Nothing to undo!");
            return false;
        }

        int id = sender.getUndoStack().pop();
        Message message = getMessageById(id);

        if (message != null) {
            User receiver = getUserById(message.getReceiverId());

            sender.getSent().delete(id);

            if (receiver != null) {
                receiver.getReceived().delete(id);
                receiver.getFavorites().remove(id);
            }

            removeMessageFromList(id); 
        }

        System.out.println("Last message removed successfully!");
        return true;
    }

    



    public boolean searchContact(User user, int contactId) {
        if (user.getContacts().contains(contactId)) {
            System.out.println("Contact found! ID " + contactId);
            return true;
        }

        System.out.println("NOT FOUND");
        return false;
    }

  



    
    public void showContactsSorted(User user) {
        int n = user.getContacts().size();

        if (n == 0) {
            System.out.println("No contacts.");
            return;
        }

        int[] ids = new int[n];
        int[] counts = new int[n];

        Node node = user.getContacts().getHead();
        int i = 0;
        while (node != null) {
            ids[i] = node.data;
            counts[i] = messageCount(user, node.data);
            i++;
            node = node.next;
        }

         
        for (int a = 0; a < n - 1; a++) {
            int max = a;
            for (int b = a + 1; b < n; b++) {
                if (counts[b] > counts[max]) {
                    max = b;
                }
            }

         swap.swapCounts(counts, a, max);
         swap.swapIds(ids, a, max);

        } 
 
        for (int k = 0; k < n; k++) {
            System.out.println("Contact ID " + ids[k] + " - " + counts[k] + " messages");
        }
    }

    
    
    
    public void showSent(User user) {
        printMessages(user.getSent().getHead(), false);
    }

  


    public void showReceivedFrom(User user, int contactId) {
        boolean found = false;

        Node node = user.getReceived().getHead();
        while (node != null) {
            Message m = getMessageById(node.data);
            if (m != null && m.getSenderId() == contactId) {
                printMessage(m, true);
                found = true;
            }
            node = node.next;
        }

        if (!found) {
            System.out.println("No messages");
        }
    }

   


    public boolean addFavorite(User user, int messageId) {
        Message message = getMessageById(messageId);

        if (message == null) {
            System.out.println("Message not found!");
            return false;
        }

        if (message.getReceiverId() != user.getId()) {
            System.out.println("You can only favorite received messages!");
            return false;
        }

        if (user.getFavorites().contains(messageId)) {
            System.out.println("Already in favorites!");
            return false;
        }
    
        user.getFavorites().enqueue(messageId);
        System.out.println("Added to favorites!");
        return true;
    }

    public boolean removeOldestFavorite(User user) {
        if (user.getFavorites().isEmpty()) {
            System.out.println("No favorites!");
            return false;
        }

        user.getFavorites().dequeue();
        System.out.println("Oldest favorite removed!");
        return true;
    }

    public void showFavorites(User user) {
        printMessages(user.getFavorites().getFront(), true);
    }

    public void showInbox(User user) {
        printMessages(user.getReceived().getHead(), true);
    }

}
//                                    الحمد لله رب العالمين 
