
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class IsItInTheFile {

    private static boolean checkStringExistInFile(String fileName, String targetString) throws IOException {
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            while (scanner.hasNextLine()) {
                if (targetString.equals(scanner.nextLine())) {
                    return true;
                }
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String searchedFor = scanner.nextLine();

        // Check whether the string is found or not in the file.
        // If the file is not exist (because of wrong name spelling), print "Reading the
        // file ... failed"
        try {
            if (checkStringExistInFile(file, searchedFor)) {
                System.out.println("Found!");
            } else {
                System.out.println("Not found.");
            }
        } catch (IOException e) {
            System.out.println("Reading the file " + file + " failed.");
        }

    }
}
