import java.util.Scanner;

public class Adult {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Adult's Only!");

        while (true) {
            System.out.print("Please enter your age: ");
            int age = scanner.nextInt();

            if (age < 18) {
                System.out.println("You are a child. Access denied.");
            } else {
                System.out.println("Access granted. Welcome, adult!");
                break;
            }
        }

        scanner.close();
    }
}
    

