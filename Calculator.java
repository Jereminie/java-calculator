import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            
            while (true) {
                try {
                    System.out.println("enter statements");
                    String in = scanner.nextLine();
                    if (in.equals("end")) {
                        break;
                    } else {
                        String[] input = in.split(" ");

                        // for(String j : input) {
                        //     System.out.println(j);
                        // }

                        int n = Integer.parseInt(input[0]);
                        String operation = input[1];
                        int m = Integer.parseInt(input[2]);

                        if ("+".equals(operation)) {
                            System.out.println(plus(n, m));
                        } else if ("-".equals(operation)) {
                            System.out.println(minus(n, m));
                        } else if ("*".equals(operation)) {
                            System.out.println(multiply(n, m));
                        } else if ("/".equals(operation)) {
                            System.out.println(division(n, m));
                        } else {
                            System.out.println("Wrong Statement");
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Wrong Statememts");
                }
            }
        }
    }

    public static int plus(int a, int b) {
        return a + b;
    }

    public static int minus(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int division(int a, int b) {
        return a / b;
    }
}