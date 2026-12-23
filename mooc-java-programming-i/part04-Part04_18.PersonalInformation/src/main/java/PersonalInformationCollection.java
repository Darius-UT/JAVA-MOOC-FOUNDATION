
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PersonalInformationCollection {

    private static void getUserInput(List<PersonalInformation> infoCollection) {
        Scanner scanner = new Scanner(System.in);

        while (true) {

            // Processing first name
            System.out.print("First name: ");
            String firstName = scanner.nextLine();

            if (firstName.isEmpty()) {
                break;
            }

            // Processing last name
            System.out.print("Last name: ");
            String lastName = scanner.nextLine();

            // Processing identification number
            System.out.print("Identification number: ");
            String identificationNumber = scanner.nextLine();

            infoCollection.add(new PersonalInformation(firstName, lastName, identificationNumber));
        }

        System.out.println();
    }

    private static void helperPrint(List<PersonalInformation> infoCollection) {
        for (PersonalInformation info : infoCollection) {
            if (info == null) {
                System.out.println("Null Object");
                return;
            }

            System.out.println(info.getFirstName() + " " + info.getLastName());
        }
    }

    public static void main(String[] args) {
        // implement here your program that uses the PersonalInformation class

        List<PersonalInformation> infoCollection = new ArrayList<>();

        getUserInput(infoCollection);

        helperPrint(infoCollection);

    }
}
