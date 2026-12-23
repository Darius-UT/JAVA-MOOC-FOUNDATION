
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GuestListFromAFile {

    // Get guest list from a specific file
    private static List<String> getGuestListFromFile(String fileName) throws IOException {
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            List<String> res = new ArrayList<>();

            while (scanner.hasNextLine()) {
                res.add(scanner.nextLine());
            }

            return res;
        }
    }

    // Check whether the given name is in the lists
    // Print the result
    private static void checkNameExist(List<String> list, String name) {
        if (list.contains(name)) {
            System.out.println("The name is on the list.");
        } else {
            System.out.println("The name is not on the list.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        List<String> list = new ArrayList<>();

        // Reading the file + return the list of all guests.
        // If any errors, just print it out.
        try {
            list = getGuestListFromFile(file);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Enter names, an empty line quits.");
        while (true) {
            String name = scanner.nextLine();
            // Safe guard
            if (name.isEmpty()) {
                break;
            }
            checkNameExist(list, name);
        }

        System.out.println("Thank you!");
    }
}
