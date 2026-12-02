class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int totalBooks = 0;

    Book(int bookID, String title, String author, double price) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.price = price;

        totalBooks++;
    }

    void display() {
        System.out.println("Book ID : " + bookID);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.println("Price   : Rs." + price);
        System.out.println();
    }
++++++
    void search(int id) {
        if (bookID == id) {
            System.out.println("Book found:");
            display();
        } else {
            System.out.println("Book ID does not match.");
        }
    }
    void search(String bookTitle) {
        if (title.equalsIgnoreCase(bookTitle)) {
            System.out.println("Book found:");
            display();
        } else {
            System.out.println("Book title does not match.");
        }
    }

    Book costlier(Book b) {
        if (this.price > b.price) {
            return this;
        } else {
            return b;
        }
    }
}

public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming",
                          "James Gosling", 550);

        Book b2 = new Book(102, "Python Programming",
                          "Guido van Rossum", 450);

        Book b3 = new Book(103, "Data Structures",
                          "Mark Allen", 650);

        System.out.println("----- BOOK 1 -----");
        b1.display();

        System.out.println("----- BOOK 2 -----");
        b2.display();

        System.out.println("----- BOOK 3 -----");
        b3.display();

        System.out.println("----- SEARCH BY BOOK ID -----");
        b1.search(101);

        System.out.println("----- SEARCH BY TITLE -----");
        b2.search("Python Programming");

        System.out.println("----- COSTLIER BOOK -----");

        Book costly = b1.costlier(b3);

        System.out.println("Costlier book is:");
        costly.display();

        System.out.println("----- TOTAL BOOKS -----");
        System.out.println("Total number of books created: "
                           + Book.totalBooks);
    }
}



