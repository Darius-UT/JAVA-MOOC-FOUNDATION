
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    private static void printFileContent(String fileName) throws IOException {
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {

            long lineNumber = 0; // Use to show in error message for more specific
            while (scanner.hasNextLine()) {
                String contentLine = scanner.nextLine();
                lineNumber++;

                // safe guard
                if (contentLine.isEmpty()) {
                    continue;
                }

                // input format condition
                String[] parts = contentLine.split(",", -1);
                if (parts.length < 2) {
                    System.out.println("The input format is wrong (lack of information). Look at line " + lineNumber);
                    continue;
                }

                // check name format (pars[0])
                String name = parts[0].strip();
                if (name.isEmpty()) {
                    System.out.println("Lack of name. Look at line " + lineNumber);
                    continue;
                }

                // check age format (part[1])
                int age = 0;
                try {
                    age = Integer.parseInt(parts[1]);
                } catch (NumberFormatException e) {
                    System.out.println(
                            "Invalid age at line " + lineNumber + "\n"
                                    + e);
                    continue;
                }

                System.out.println(name + ", age: " + age + (age == 1 ? " year" : " years"));
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String fileName = scanner.nextLine();

        try {
            printFileContent(fileName);
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
