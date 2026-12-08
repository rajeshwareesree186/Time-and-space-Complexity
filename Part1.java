
class Part1 {

    public static void main(String[] args) {

        // 1. PRIME NUMBER

        int n1 = 17;
        boolean prime1 = true;

        if (n1 <= 1) {
            prime1 = false;
        } else {
            for (int i = 2; i < n1; i++) {
                if (n1 % i == 0) {
                    prime1 = false;
                    break;
                }
            }
        }

        System.out.println("1. Prime - Brute Force: " +
                (prime1 ? "Prime" : "Not Prime"));


        int n2 = 17;
        boolean prime2 = true;

        if (n2 <= 1) {
            prime2 = false;
        } else {
            for (int i = 2; i <= n2 / i; i++) {
                if (n2 % i == 0) {
                    prime2 = false;
                    break;
                }
            }
        }

        System.out.println("1. Prime - Optimized: " +
                (prime2 ? "Prime" : "Not Prime"));


        // 2. PALINDROME NUMBER

        int n3 = 121;
        int original = n3;
        int reverse = 0;

        while (n3 > 0) {
            int digit = n3 % 10;
            reverse = reverse * 10 + digit;
            n3 = n3 / 10;
        }

        System.out.println("2. Palindrome - Brute Force: " +
                (original == reverse ? "Palindrome" : "Not Palindrome"));


        int n4 = 12321;
        boolean palindrome = true;
        int divisor = 1;

        while (n4 / divisor >= 10) {
            divisor = divisor * 10;
        }

        while (n4 > 0) {
            int first = n4 / divisor;
            int last = n4 % 10;

            if (first != last) {
                palindrome = false;
                break;
            }

            n4 = (n4 % divisor) / 10;
            divisor = divisor / 100;
        }

        System.out.println("2. Palindrome - Optimized: " +
                (palindrome ? "Palindrome" : "Not Palindrome"));


        // 3. SUM OF DIGITS

        int n5 = 1234;
        String s = String.valueOf(n5);
        int sum1 = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            sum1 = sum1 + digit;
        }

        System.out.println("3. Sum - Brute Force: " + sum1);


        int n6 = 1234;
        int sum2 = 0;

        while (n6 > 0) {
            int digit = n6 % 10;
            sum2 = sum2 + digit;
            n6 = n6 / 10;
        }

        System.out.println("3. Sum - Optimized: " + sum2);


        // 4. LARGEST DIGIT

        int n7 = 58321;
        String str = String.valueOf(n7);
        int largest1 = 0;

        for (int i = 0; i < str.length(); i++) {
            int digit = str.charAt(i) - '0';

            if (digit > largest1) {
                largest1 = digit;
            }
        }

        System.out.println("4. Largest Digit - Brute Force: " + largest1);


        int n8 = 58321;
        int largest2 = 0;

        while (n8 > 0) {
            int digit = n8 % 10;

            if (digit > largest2) {
                largest2 = digit;
            }

            n8 = n8 / 10;
        }

        System.out.println("4. Largest Digit - Optimized: " + largest2);


        // 5. ARMSTRONG NUMBER

        int n9 = 153;
        int temp1 = n9;
        String number = String.valueOf(n9);
        int count1 = number.length();
        int sum3 = 0;

        while (temp1 > 0) {
            int digit = temp1 % 10;
            sum3 = sum3 + (int) Math.pow(digit, count1);
            temp1 = temp1 / 10;
        }

        if (sum3 == n9) {
            System.out.println("5. Armstrong - Brute Force: Armstrong");
        } else {
            System.out.println("5. Armstrong - Brute Force: Not Armstrong");
        }


        int n10 = 153;
        int temp2 = n10;
        int count2 = 0;
        int sum4 = 0;

        while (temp2 > 0) {
            count2++;
            temp2 = temp2 / 10;
        }

        temp2 = n10;

        while (temp2 > 0) {
            int digit = temp2 % 10;
            int power = 1;

            for (int i = 1; i <= count2; i++) {
                power = power * digit;
            }

            sum4 = sum4 + power;
            temp2 = temp2 / 10;
        }

        if (sum4 == n10) {
            System.out.println("5. Armstrong - Optimized: Armstrong");
        } else {
            System.out.println("5. Armstrong - Optimized: Not Armstrong");
        }
    }
}
