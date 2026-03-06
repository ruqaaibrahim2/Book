public class Book {
    private String title;
    private String author;
    private String year;

    // Constructor without using "this"
    public Book(String t, String a, String y) {
        title = t;
        author = a;
        year = y;
    }

    public void printTitle() {
        System.out.println("Title: " + title);
    }

    public void printAuthor() {
        System.out.println("Author: " + author);
    }

    public void printYear() {
        System.out.println("Year: " + year);
    }
}