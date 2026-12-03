 import java.util.Scanner;

public class example {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1. Solving the Scanner buffer issue
        System.out.print("Enter your Age: ");
        int age = in.nextInt();
        in.nextLine(); // Clear newline buffer

        System.out.print("Enter your Full Name: ");
        String name = in.nextLine();

        System.out.println("Hello " + name + ", Age: " + age);

        // 2. do-while loop (Runs at least once even if condition is false)
        int count = 10;
        do {
            System.out.println("This prints at least once, even though count = " + count);
            count++;
        } while (count < 5); // Condition is false, but already printed once!
        
        in.close();
    }
}
    

