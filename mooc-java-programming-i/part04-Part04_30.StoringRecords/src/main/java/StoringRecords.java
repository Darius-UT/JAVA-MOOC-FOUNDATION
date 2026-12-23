
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StoringRecords {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Filename:");
        String file = scan.nextLine();

        List<Person> records = readRecordsFromFile(file);

        System.out.println("Persons: " + records.size());

        System.out.println("Persons:");
        for (Person person : records) {
            System.out.println(person);

        }

        scan.close();

    }

    // This method recieves file (String) as a parameter
    // then, creates Person objects + add to List
    // finally, returns the list of all Person Objects
    public static ArrayList<Person> readRecordsFromFile(String fileName) {
        ArrayList<Person> persons = new ArrayList<>();

        try (Scanner scanner = new Scanner(Paths.get(fileName))) {

            long lineNumber = 0; // use to track the line number for easier debugging
            while (scanner.hasNextLine()) {
                String contentLine = scanner.nextLine();
                lineNumber++;

                // Safe Guard: if the line is empty, just moving on and processing the next
                // line.
                if (contentLine.isBlank()) {
                    continue;
                }

                String[] parts = contentLine.split(",", -1);

                // input condition
                // ex:
                // Stella
                // 23
                if (parts.length != 2) {
                    System.err.println("Invalid format: lack of information. Look at line: " + lineNumber + "\n");
                    continue;
                }

                String name = parts[0].strip();
                if (name.isEmpty()) {
                    System.err.println("The name is empty. Look at line: " + lineNumber + "\n");
                    continue;
                }

                int age;
                try {
                    age = Integer.parseInt(parts[1].strip());
                } catch (NumberFormatException e) {
                    System.err.println("Cannot convert parts[1] to integer format. Look at line: " + lineNumber + "\n");
                    System.err.println(e);
                    continue;
                }
                if (age < 0) {
                    System.err.println("Invalid range of age. Look at line: " + lineNumber + "\n");
                    continue;
                }

                // create new Person Object and add to the List.
                persons.add(new Person(name, age));
            }

            if (scanner.ioException() != null) {
                throw scanner.ioException();
            }

        } catch (IOException e) {
            System.out.println(e);
        }

        return persons;
    }
}
