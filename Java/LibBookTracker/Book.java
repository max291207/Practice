public class Book{
    String title;
    String author;
    boolean isAvailable;
    static int numBooks; 

    Book(String title, String author, boolean isAvailable){
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
        numBooks++;
    }
    Book(String title, boolean isAvailable){
        this.title = title;
        this.author = "Unknown";
        this.isAvailable = isAvailable;
        numBooks++;
    }
    
}