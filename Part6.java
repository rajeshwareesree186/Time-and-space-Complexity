
public class Part6 {
    public static void main(String[] args) {

        // 26. Find GCD of two numbers

        int a = 24;
        int b = 36;

        // Brute Force
        int gcd1 = 1;
        int min = Math.min(a, b);

        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0) {
                gcd1 = i;
            }
        }

        System.out.println("26. GCD - Brute Force: " + gcd1);

        // Optimized - Euclidean Algorithm
        int x = a;
        int y = b;

        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int gcd2 = x;

        System.out.println("26. GCD - Optimized: " + gcd2);


        // 27. Find LCM of two numbers

        int num1 = 12;
        int num2 = 18;

        // Brute Force
        int lcm1 = Math.max(num1, num2);

        while (true) {
            if (lcm1 % num1 == 0 && lcm1 % num2 == 0) {
                break;
            }
            lcm1++;
        }

        System.out.println("27. LCM - Brute Force: " + lcm1);

        // Optimized - Using GCD
        int p = num1;
        int q = num2;

        while (q != 0) {
            int temp = q;
            q = p % q;
            p = temp;
        }

        int gcd = p;
        int lcm2 = (num1 / gcd) * num2;

        System.out.println("27. LCM - Optimized: " + lcm2);


        // 28. Check whether a number is perfect

        int n = 28;

        // Brute Force
        int sum1 = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum1 += i;
            }
        }

        boolean perfect1 = sum1 == n;

        System.out.println("28. Perfect Number - Brute Force: " + perfect1);

        // Optimized - Divisor Pairs
        int sum2 = 1;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                sum2 += i;

                if (i != n / i) {
                    sum2 += n / i;
                }
            }
        }

        boolean perfect2 = n > 1 && sum2 == n;

        System.out.println("28. Perfect Number - Optimized: " + perfect2);


        // 29. Sum of first N natural numbers

        int N = 10;

        // Brute Force
        int total1 = 0;

        for (int i = 1; i <= N; i++) {
            total1 += i;
        }

        System.out.println("29. Sum - Brute Force: " + total1);

        // Optimized - Formula
        int total2 = N * (N + 1) / 2;

        System.out.println("29. Sum - Optimized: " + total2);


        // 30. Check whether a number is power of 2

        int number = 16;

        // Brute Force
        int temp = number;
        boolean power1 = false;

        if (temp > 0) {
            while (temp % 2 == 0) {
                temp = temp / 2;
            }

            if (temp == 1) {
                power1 = true;
            }
        }

        System.out.println("30. Power of 2 - Brute Force: " + power1);

        // Optimized - Bitwise AND
        boolean power2 = number > 0 && (number & (number - 1)) == 0;

        System.out.println("30. Power of 2 - Optimized: " + power2);
    }
}
