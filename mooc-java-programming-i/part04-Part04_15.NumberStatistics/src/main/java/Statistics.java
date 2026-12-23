import java.util.ArrayList;
import java.util.List;

public class Statistics {

    private List<Integer> listOfNumbers;
    private int sum;

    public Statistics() {
        this.listOfNumbers = new ArrayList<>();
        this.sum = 0;
    }

    // a method addNumber adds a new number to the statistics
    public void addNumber(int number) {
        this.listOfNumbers.add(number);
        this.sum += number;
    }

    // a method getCount tells the number of added numbers
    public int getCount() {
        return this.listOfNumbers.size();
    }

    // the sum method tells the sum of the numbers added
    // (the sum of an empty number statistics object is 0)
    public int sum() {
        return this.sum; 
    }

    // public int sumOfEven() {
    //     int result = 0;

    //     for (int num : this.listOfNumbers) {
    //         if (num % 2 == 0) {
    //             result += num;
    //         }
    //     }

    //     return result;
    // }

    // public int sumOfOdd() {
    //     int result = 0;

    //     for (int num : this.listOfNumbers) {
    //         if (num % 2 != 0) {
    //             result += num;
    //         }
    //     }

    //     return result;
    // }

    public double average() {
        if (this.listOfNumbers.isEmpty()) {
            return 0;
        }

        return (double) this.sum / this.listOfNumbers.size();
    }
}
