public class Main {

    // Book data model
    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        public Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        @Override
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    // Singly linked list node
    static class BookNode {
        Book data;
        BookNode next;

        public BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    // Doubly linked list node
    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        public HistoryNode(Book data) {
            this.data = data;
        }
    }

    // Task 1 and Task 2: Singly Linked List operations
    static class BookCatalog {

        // Removes duplicates from a list sorted by bookId.
        public static BookNode removeDuplicates(BookNode head) {
            BookNode current = head;

            while (current != null && current.next != null) {
                if (current.data.bookId == current.next.data.bookId) {
                    current.next = current.next.next;
                } else {
                    current = current.next;
                }
            }
            return head;
        }

        // Recursively searches titles without using loops.
        public static int searchByTitleRecursive(BookNode head, String query) {
            if (head == null) {
                return 0;
            }

            int count = 0;
            if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
                System.out.println("Found: " + head.data);
                count = 1;
            }

            return count + searchByTitleRecursive(head.next, query);
        }

        public static void display(BookNode head) {
            BookNode current = head;
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println(" -> null");
        }
    }

    // Task 3: Doubly Linked List
    static class ReadingHistory {
        HistoryNode head;
        HistoryNode tail;

        // Adds a book at the end in O(1) time.
        public void addHistory(Book book) {
            HistoryNode newNode = new HistoryNode(book);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        public boolean removeHistory(int bookId) {
            HistoryNode current = head;

            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current.prev != null) {
                        current.prev.next = current.next;
                    } else {
                        head = current.next;
                    }

                    if (current.next != null) {
                        current.next.prev = current.prev;
                    } else {
                        tail = current.prev;
                    }
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        public void displayForward() {
            System.out.print("History (Forward): ");
            HistoryNode current = head;

            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }

        public void displayBackward() {
            System.out.print("History (Backward): ");
            HistoryNode current = tail;

            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }

    // Task 4: Stack implemented using linked list
    static class ReturnStack {
        static class StackNode {
            Book data;
            StackNode next;

            StackNode(Book data) {
                this.data = data;
            }
        }

        StackNode top;

        // Push
        public void returnBook(Book book) {
            StackNode newNode = new StackNode(book);
            newNode.next = top;
            top = newNode;
        }

        // Pop
        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }

            Book book = top.data;
            top = top.next;
            return book;
        }

        // Peek
        public Book peekTopReturn() {
            if (top == null) {
                return null;
            }
            return top.data;
        }
    }

    // Task 5: Queue implemented using linked list
    static class ReservationQueue {
        static class QueueNode {
            String studentName;
            QueueNode next;

            QueueNode(String studentName) {
                this.studentName = studentName;
            }
        }

        QueueNode front;
        QueueNode rear;

        // Enqueue
        public void joinWaitlist(String studentName) {
            QueueNode newNode = new QueueNode(studentName);

            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        // Dequeue
        public String allocateBook() {
            if (front == null) {
                return null;
            }

            String student = front.studentName;
            front = front.next;

            if (front == null) {
                rear = null;
            }
            return student;
        }

        public void displayWaitlist() {
            System.out.print("Current Waitlist: ");
            QueueNode current = front;

            while (current != null) {
                System.out.print(current.studentName);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b1Duplicate = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(102, "Java Basics", "James", 300.0);
        Book b3 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b4 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b5 = new Book(105, "Computer Networks", "Andrew", 700.0);

        // Create sorted singly linked list
        BookNode head = new BookNode(b1);
        head.next = new BookNode(b1Duplicate);
        head.next.next = new BookNode(b2);
        head.next.next.next = new BookNode(b3);
        head.next.next.next.next = new BookNode(b4);
        head.next.next.next.next.next = new BookNode(b5);

        System.out.println("TASK 1: REMOVE DUPLICATES");
        head = BookCatalog.removeDuplicates(head);
        System.out.print("Unique Catalog: ");
        BookCatalog.display(head);

        System.out.println("\nTASK 2: RECURSIVE TITLE SEARCH");
        System.out.println("Recursive Search Results for 'data':");
        int matches = BookCatalog.searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + matches);

        System.out.println("\nTASK 3: BROWSING HISTORY");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b2);
        history.addHistory(b4);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        System.out.println("\nTASK 4: BOOK RETURN DROP-BOX");
        ReturnStack returnStack = new ReturnStack();
        returnStack.returnBook(b1);
        returnStack.returnBook(b3);
        returnStack.returnBook(b5);
        System.out.println("Top of Drop-Box: " + returnStack.peekTopReturn());
        System.out.println("Processed Return: " + returnStack.processReturn());
        System.out.println("Next Top of Drop-Box: " + returnStack.peekTopReturn());

        System.out.println("\nTASK 5: RESERVATION WAITLIST");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
