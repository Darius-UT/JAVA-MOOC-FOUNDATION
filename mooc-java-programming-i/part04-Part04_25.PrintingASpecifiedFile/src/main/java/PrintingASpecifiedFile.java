
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class PrintingASpecifiedFile {

    // Print file content but not handle exception, just declare
    private static void printFileContent(String fileName) throws IOException {
        try (Scanner fileScanner = new Scanner(Paths.get(fileName))) {
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
        }
    }

    public static void main(String[] args) {
        // Ask user to give a file name
        Scanner inputScanner = new Scanner(System.in);
        System.out.println("Which file should have its contents printed?");
        String fileName = inputScanner.nextLine();

        // Read content of the file and print it all
        // If there is any error, just print it out.
        try {
            printFileContent(fileName);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
