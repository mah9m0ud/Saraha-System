# Saraha System

A console-based Saraha (anonymous messaging) system written in **Java** as a Data Structures course project.

## About
Users can register, log in, and exchange messages through a terminal menu.
The whole project is built **by hand using only data structures from the course**, with no external libraries or ready-made collections (no `HashMap`, `ArrayList`, etc.)
## Project Workflow
![Workflow](workflow.png)
.

## Data Structures Used
- **Singly Linked List**: stores users, messages, and each user's contacts
- **Stack** (linked-list based): used for undo
- **Queue** (linked-list based): used for favorites

## Project Structure
| File | Description |
|------|-------------|
| `ConsoleMain.java` | Program entry point and terminal menu |
| `SarahaSystem.java` | Core operations of the system |
| `User.java` | User class |
| `Message.java` | Message class |
| `Node.java` | Node used by the data structures |
| `SingleLinkedList.java` | Custom singly linked list |
| `stackLinkedList.java` | Custom stack |
| `LinkedListQueue.java` | Custom queue |

## How to Run
```
javac *.java
java ConsoleMain
```

## Author
Mahmoud Mohamed, Faculty of Computers and Information
