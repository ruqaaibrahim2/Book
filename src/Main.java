import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book("Java Basics", "Ali", "2020"));
        books.add(new Book("OOP Concepts", "Sara", "2021"));

        for (Book b : books) {
            b.printTitle();
            b.printAuthor();
            b.printYear();
            System.out.println("--------------");
        }
    }
}