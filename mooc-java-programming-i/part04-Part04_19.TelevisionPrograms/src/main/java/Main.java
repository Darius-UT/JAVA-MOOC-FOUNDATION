import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // implement here your program that uses the TelevisionProgram class

        List<TelevisionProgram> programs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Name: ");
            String programName = scanner.nextLine();

            if (programName.isEmpty()) {
                break;
            }

            System.out.print("Duration: ");
            int programDuration = Integer.parseInt(scanner.nextLine());

            programs.add(new TelevisionProgram(programName, programDuration));
        }

        System.out.print("Program's maximum duration? ");
        int programMaximumDuration = Integer.parseInt(scanner.nextLine());

        // find suitable programs
        for (TelevisionProgram program : programs) {
            if (program.getDuration() <= programMaximumDuration) {
                System.out.println(program);
            }
        }

    }
}
