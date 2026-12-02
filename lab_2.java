class Student {
    String USN;
    String Name;

    Student(String usn, String name) {
        USN = usn;
        Name = name;
    }

    void display() {
        System.out.println("USN : " + USN);
        System.out.println("Name : " + Name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Student s1 = new Student("1AB23CS001", "Rahul");
        Student s2 = new Student("1AB23CS002", "Priya");
        Student s3 = new Student("1AB23CS003", "Kiran");

        System.out.println("Student 1");
        s1.display();

        System.out.println("\nStudent 2");
        s2.display();

        System.out.println("\nStudent 3");
        s3.display();
    }
}
: class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int count = 0;

    Book(int bookID, String title, String author, double price) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }

    void display() {
        System.out.println("Book ID : " + bookID);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
    }

    void search(int id) {
        if (bookID == id) {
            System.out.println("Book Found");
            display();
        }
    }

    void search(String name) {
        if (title.equalsIgnoreCase(name)) {
            System.out.println("Book Found");
            display();
        }
    }

    Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }
}

public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming", "James Gosling", 500);
        Book b2 = new Book(102, "C Programming", "Dennis Ritchie", 400);
        Book b3 = new Book(103, "Python Basics", "Guido Rossum", 600);

        System.out.println("--- Book Details ---");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        System.out.println("\nTotal number of books: " + Book.count);

        System.out.println("\n--- Search by Book ID ---");
        b1.search(102);
        b2.search(102);
        b3.search(102);

        System.out.println("\n--- Search by Title ---");
        b1.search("Python Basics");
        b2.search("Python Basics");
        b3.search("Python Basics");

        Book expensive = b1.costlier(b2);
        expensive = expensive.costlier(b3);

        System.out.println("\n--- Costlier Book ---");
        expensive.display();
    }
}



class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int count = 0;

    Book(int bookID, String title, String author, double price) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }

    void display() {
        System.out.println("Book ID : " + bookID);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
    }

    void search(int id) {
        if (bookID == id) {
            System.out.println("Book Found");
            display();
        }
    }

    void search(String name) {
        if (title.equalsIgnoreCase(name)) {
            System.out.println("Book Found");
            display();
        }
    }

    Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }
}

public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming", "James Gosling", 500);
        Book b2 = new Book(102, "C Programming", "Dennis Ritchie", 400);
        Book b3 = new Book(103, "Python Basics", "Guido Rossum", 600);

        System.out.println("--- Book Details ---");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        System.out.println("\nTotal number of books: " + Book.count);

        System.out.println("\n--- Search by Book ID ---");
        b1.search(102);
        b2.search(102);
        b3.search(102);

        System.out.println("\n--- Search by Title ---");
        b1.search("Python Basics");
        b2.search("Python Basics");
        b3.search("Python Basics");

        Book expensive = b1.costlier(b2);
        expensive = expensive.costlier(b3);

        System.out.println("\n--- Costlier Book ---");
        expensive.display();
    }
}