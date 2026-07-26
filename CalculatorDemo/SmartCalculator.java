public class SmartCalculator {

    private double firstValue;
    private double secondValue;

    public SmartCalculator() {
        firstValue = 0;
        secondValue = 0;
    }

    public SmartCalculator(double firstValue, double secondValue) {
        this.firstValue = firstValue;
        this.secondValue = secondValue;
    }

    public void updateValues(double firstValue, double secondValue) {
        this.firstValue = firstValue;
        this.secondValue = secondValue;
    }

    public double add() {
        return firstValue + secondValue;
    }

    public double subtract() {
        return firstValue - secondValue;
    }

    public double multiply() {
        return firstValue * secondValue;
    }

    public double divide() {
        if (secondValue == 0)
            return 0;
        return firstValue / secondValue;
    }

    public double average() {
        return (firstValue + secondValue) / 2;
    }

    public void displayNumbers() {
        System.out.println("First Number : " + firstValue);
        System.out.println("Second Number: " + secondValue);
    }
}   