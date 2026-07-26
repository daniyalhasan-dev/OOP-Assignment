public class CalculatorApp {

    public static void main(String[] args) {

        SmartCalculator calculator = new SmartCalculator(18, 6);

        calculator.displayNumbers();

        System.out.println("Addition      : " + calculator.add());
        System.out.println("Subtraction   : " + calculator.subtract());
        System.out.println("Multiplication: " + calculator.multiply());
        System.out.println("Division      : " + calculator.divide());
        System.out.println("Average       : " + calculator.average());

    }
}