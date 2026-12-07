import java.util.Scanner;

public class main{
    public static void main(String[] args){
        Book book1 = new Book("The Kingdom of Fantasy", "Geronimo Stilton", true);
        Book book2 = new Book("The Pheonix of Destiny", "Geronimo Stilton", false);
        Book book3 = new Book("The Quest for Paradise", true);

        Book[] books = {book1, book2, book3};
        for(Book book : books){
            System.out.printf("Title: %s | Author: %s | Available: %b\n", book.title, book.author, book.isAvailable);
        }
        System.out.println("total number of books: " + Book.numBooks);
    }
}