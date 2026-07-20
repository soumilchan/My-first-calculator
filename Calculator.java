import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        System.out.println("=== Welcome to My First Scientific Calculator ===");

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("\nAvailable Operations:");
            System.out.println("+ : Addition");
            System.out.println("- : Subtraction");
            System.out.println("* : Multiplication");
            System.out.println("/ : Division");
            System.out.println("% : Modulus");
            System.out.println("^ : Power");
            System.out.println("s : Square Root");
            System.out.println("i : Sin");
            System.out.println("c : Cos");
            System.out.println("t : Tan");
            
            System.out.print("\nEnter first number: ");
            double num1 = sc.nextDouble();
            
            System.out.print("Enter second number (Enter 0 if not needed): ");
            double num2 = sc.nextDouble();
            
            System.out.print("Enter an operator (+, -, *, /, %, ^, s, i, c, t): ");
            char operator = sc.next().charAt(0);
            
            double result;
            
            switch (operator) {
                
                case '+' -> result = num1 + num2;
                
                case '-' -> result = num1 - num2;
                
                case '*' -> result = num1 * num2;
                
                case '/' -> {
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                        sc.close();
                        return;
                    }
                    result = num1 / num2;
                }
                
                case '%' -> result = num1 % num2;
                
                case '^' -> result = Math.pow(num1, num2);
                
                case 's' -> result = Math.sqrt(num1);
                
                case 'i' -> result = Math.sin(Math.toRadians(num1));
                
                case 'c' -> result = Math.cos(Math.toRadians(num1));
                
                case 't' -> result = Math.tan(Math.toRadians(num1));
                
                default -> {
                    System.out.println("Invalid Operator!");
                    sc.close();
                    return;
                }
            }
            
            System.out.println("\nResult = " + result);
            
            System.out.println("\nThank you for using My First Scientific Calculator Made By Soumil!");
        }
    }
}