mport java.util.Scanner;

public class newClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Simple Calculator");
        while (true) {
            System.out.println("Enter operation (+ - * / %) or q to quit:");
            String op = sc.next();
            if (op.equalsIgnoreCase("q")) {
                System.out.println("Goodbye");
                break;
            }
            if (!op.matches("[+\\-*/%]")) {
                System.out.println("Invalid operation");
                continue;
            }
            System.out.print("Enter first number: ");
            if (!sc.hasNextDouble()) { sc.next(); System.out.println("Invalid number"); continue; }
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            if (!sc.hasNextDouble()) { sc.next(); System.out.println("Invalid number"); continue; }
            double b = sc.nextDouble();
            double res;
            switch (op) {
                case "+": res = a + b; break;
                case "-": res = a - b; break;
                case "*": res = a * b; break;
                case "/":
                    if (b == 0) { System.out.println("Error: division by zero"); continue; }
                    res = a / b; break;
                case "%":
                    if (b == 0) { System.out.println("Error: division by zero"); continue; }
                    res = a % b; break;
                default: System.out.println("Unknown error"); continue;
            }
            System.out.println("Result: " + res);
        }
        sc.close();
    }
}
