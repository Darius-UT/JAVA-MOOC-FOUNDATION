public class Multiplier {

    private int value;

    public Multiplier(int number) {
        this.value = number;
    }

    public int multiply(int number) {
        this.value *= number;
        return this.value;
    }

}
