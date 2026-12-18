
import java.util.*;

/*
   //اللهم صّلِ وسَلّمْ عَلۓِ نَبِيْنَامُحَمد ﷺ
   سبحان الله وبحمده سبحان الله العظيم
   لاحول ولاقوة الا بالله العلي العظيم
     
       يا ساتر يارب   

                               *******   استر يا دولي  *******
 
 */
public class ConsoleMain {

    static Scanner cin = new Scanner(System.in);
    static SarahaSystem elKing = new SarahaSystem();

    public static void main(String[] args) {

        boolean soso = true;

        while (soso) {
            System.out.println(" (saraha ** project)");
            System.out.println("(1) Create  Account");
            System.out.println("(2) Sign in");
            System.out.println("(0) Exit");

            System.out.print("Choose: ");
            int choice = cin.nextInt();
            cin.nextLine();

            if (choice == 1) {
                System.out.print("Username : ");
                String username = cin.nextLine();
                System.out.print("Password : ");
                String password = cin.nextLine();
                elKing.register(username, password);
            } else if (choice == 2) {
                System.out.print("Username : ");
                String username = cin.nextLine();
                System.out.print("Password : ");
                String password = cin.nextLine();

                User user = elKing.login(username, password);
                if (user != null) {
                    userMenu(user);
                }
            } else if (choice == 0) {
                soso = false;
            } else {
                System.out.println("Please enter 1 or 2 or 0");
            }
        }

        System.out.println("Saved  Bye Bye ya dawly");
    }

    static void userMenu(User user) {

        boolean flag = true;

        while (flag) {
            System.out.println("\n--- " + user.getUsername() + " (your ID: " + user.getId() + ") ---");
            System.out.println(" (1) Send message");
            System.out.println(" (2) Undo last sent message");
            System.out.println(" (3) Add contact");
            System.out.println(" (4) Remove contact");
            System.out.println(" (5) Search contact");
            System.out.println(" (6) View contacts (most messages first )");
            System.out.println(" (7) View sent messages (latest first)");
            System.out.println(" (8) View received messages from a contact");
            System.out.println(" (9) Add a received message to favorites");
            System.out.println(" (10) Remove oldest favorite");
            System.out.println(" (11) View favorites");
            System.out.println(" (12) View inbox (all received)");
            System.out.println(" (0) Logout");

            System.out.print("Choose: ");
            int choice = cin.nextInt();
            cin.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("To user ID: ");
                    int to = cin.nextInt();
                    cin.nextLine();
                    System.out.print("Message: ");
                    String text = cin.nextLine();
                    elKing.sendMessage(user, to, text);
                    break;

                case 2:
                    elKing.undoLastMessage(user);
                    break;

                case 3:
                    System.out.print("Sender ID: ");
                    elKing.addContact(user, cin.nextInt());
                    cin.nextLine();
                    break;

                case 4:
                    System.out.print("Contact ID: ");
                    elKing.removeContact(user, cin.nextInt());
                    cin.nextLine();
                    break;

                case 5:
                    System.out.print("Contact ID: ");
                    elKing.searchContact(user, cin.nextInt());
                    cin.nextLine();
                    break;

                case 6:
                    elKing.showContactsSorted(user);
                    break;

                case 7:
                    elKing.showSent(user);
                    break;

                case 8:
                    System.out.print("Contact ID: ");
                    elKing.showReceivedFrom(user, cin.nextInt());
                    cin.nextLine();
                    break;

                case 9:
                    System.out.print("Message ID: ");
                    elKing.addFavorite(user, cin.nextInt());
                    cin.nextLine();
                    break;

                case 10:
                    elKing.removeOldestFavorite(user);
                    break;

                case 11:
                    elKing.showFavorites(user);
                    break;

                case 12:
                    elKing.showInbox(user);
                    break;

                case 0:
                    flag = false;
                    break;

                default:
                    System.out.println("Please enter 1 or 2 or 0");
            }
        }
    }

}
