
public class LogarithmicLoop {
    public static void main(String[] args) {

        // 1. Print powers of 2 until value exceeds N

        int n = 100;
        int power = 1;

        System.out.println("1. Powers of 2:");

        while (power <= n) {
            System.out.println(power);
            power = power * 2;
        }


        // 2. Count divisions by 5 until number becomes zero

        int num = 625;
        int count = 0;

        System.out.println("\n2. Number of divisions by 5:");

        while (num > 0) {
            num = num / 5;
            count++;
        }

        System.out.println(count);


        // 3. Sum of digits of a number

        int number = 12345;
        int sum = 0;

        System.out.println("\n3. Sum of digits:");

        while (number > 0) {
            int digit = number % 10;
            sum = sum + digit;
            number = number / 10;
        }

        System.out.println(sum);


        // 4. Check whether a number is a power of 2

        int value = 32;
        int temp = value;

        System.out.println("\n4. Check power of 2:");

        if (temp <= 0) {
            System.out.println("Not a power of 2");
        } else {
            while (temp % 2 == 0) {
                temp = temp / 2;
            }

            if (temp == 1) {
                System.out.println("Power of 2");
            } else {
                System.out.println("Not a power of 2");
            }
        }


        // 5. Largest power of 2 less than or equal to N

        int limit = 50;
        int largest = 1;

        System.out.println("\n5. Largest power of 2:");

        while (largest * 2 <= limit) {
            largest = largest * 2;
        }

        System.out.println(largest);
    }
}
