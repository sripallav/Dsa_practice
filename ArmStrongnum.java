public class ArmStrongnum {

    public static void main(String[] args) {

        System.out.println("All 3-digit Armstrong numbers are: ");

        // Loop from 100 to 999
        for (int i = 100; i < 1000; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
    }

    // Return type boolean (true or false)
    static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum = sum + (digit * digit * digit);
            num = num / 10;
        }

        // Returns true if original == sum, else false!
        return original == sum;
    }
}