class Book {
    private String title;
    private String author;
    private double price;
    Book(String title) {
        this.title = title;
    }
    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public double getPrice() {
        return price;
    }
}
public class Librarysystem {
    public static void main(String[] args) {

        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Python Basics", "Guido");
        Book b3 = new Book("C++ Guide", "Bjarne", 750);

        System.out.println("Book 1: " + b1.getTitle());

        System.out.println("Book 2: " + b2.getTitle() + 
                           ", Author: " + b2.getAuthor());

        System.out.println("Book 3: " + b3.getTitle() + 
                           ", Author: " + b3.getAuthor() +
                           ", Price: " + b3.getPrice());
    }
}
