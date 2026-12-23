
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class NumbersFromAFile {

    private static int countSuitableNumbersInRange(String fileName, int lowerBound, int upperBound) throws IOException {
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            int count = 0;

            while (scanner.hasNextLine()) {
                int currentNumber = Integer.parseInt(scanner.nextLine());
                if (currentNumber <= upperBound && currentNumber >= lowerBound) {
                    count++;
                }
            }

            return count;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("File? ");
        String file = scanner.nextLine();
        System.out.print("Lower bound? ");
        int lowerBound = Integer.parseInt(scanner.nextLine());
        System.out.print("Upper bound? ");
        int upperBound = Integer.parseInt(scanner.nextLine());

        // Check how many numbers which are in range [lowerBound, upperBound] can be
        // found in the file?
        // If any errors, just print it out
        try {
            int res = countSuitableNumbersInRange(file, lowerBound, upperBound);
            System.out.println("Numbers: " + res);
        } catch (IOException e) {
            System.out.println(e);
        }
    }

}
