public class Addition {

    /**
     * Adds two numbers and returns the result
     * @param a the first number
     * @param b the second number
     * @return the sum of a and b
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Main method to demonstrate addition
     */
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        
        int sum = add(num1, num2);
        
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);
        System.out.println("Sum: " + sum);
    }
}
