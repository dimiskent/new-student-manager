import java.util.Scanner;

public class Input {
    private final Scanner scanner;
    public Input() {
        scanner = new Scanner(System.in);
    }
    public void close() {
        scanner.close();
    }
    public boolean askContinue() {
        System.out.print("Do you want to continue?\ny/N: ");
        String res = scanner.next().toLowerCase();
        return res.charAt(0) == 'y';
    }
    public String next() {
        return scanner.next();
    }
    public String nextLine() {
        return scanner.nextLine();
    }
    public int nextInt(int min, int max) {
        int n;
        while (true) {
            if(scanner.hasNextInt()) {
                n = scanner.nextInt();
                if(n >= min && n <= max)
                    return n;
                else
                    System.out.printf("Must be between %d and %d%n", min, max);
            } else {
                System.out.println("Invalid input!");
                scanner.next();
                System.out.print("Input: ");
            }
        }
    }
    public double nextDouble(int min, int max) {
        double n;
        while (true) {
            if(scanner.hasNextDouble()) {
                n = scanner.nextDouble();
                if(n >= min && n <= max)
                    return n;
                else
                    System.out.printf("Must be between %d and %d%n", min, max);
            } else {
                System.out.println("Invalid input!");
                scanner.next();
                System.out.print("Input: ");
            }
        }
    }
}
