import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final List<Book> listOfBooks = new ArrayList<>();

    private static void printSuitableBooks (String arg) {
        if (arg.equals("everything")) {
            for (Book book : listOfBooks) {
                System.out.println(book);
            }
        } else if (arg.equals("name")) {
            for (Book book : listOfBooks) {
                System.out.println(book.getName());
            }
        }
    }

    public static void main(String[] args) {
        
        // implement here the program that allows the user to enter 
        // book information and to examine them

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Title: ");
            String title = scanner.nextLine();

            if (title.isEmpty()) {
                System.out.println();
                break;
            }

            System.out.print("Pages: ");
            long numberOfPages = Long.parseLong(scanner.nextLine());

            System.out.print("Publication Year: ");
            String publicationYear = scanner.nextLine();

            // add Book to List
            listOfBooks.add(new Book(title, numberOfPages, publicationYear));
        }

        System.out.print("What information will be printed? ");
        String arg = scanner.nextLine();

        // call print method
        printSuitableBooks(arg);

        listOfBooks.clear();
    }
}
