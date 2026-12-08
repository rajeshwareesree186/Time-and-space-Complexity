
import java.util.*;

class Part2 {

    public static void main(String[] args) {

        // 6. FIND DUPLICATE ELEMENTS

        int[] a1 = {1, 2, 3, 2, 4, 5};

        boolean duplicate1 = false;

        // Brute Force
        for (int i = 0; i < a1.length; i++) {
            for (int j = i + 1; j < a1.length; j++) {
                if (a1[i] == a1[j]) {
                    duplicate1 = true;
                    break;
                }
            }
            if (duplicate1) {
                break;
            }
        }

        System.out.println("6. Duplicate - Brute Force: " + duplicate1);

        // Optimized
        HashSet<Integer> set = new HashSet<>();
        boolean duplicate2 = false;

        for (int num : a1) {
            if (!set.add(num)) {
                duplicate2 = true;
                break;
            }
        }

        System.out.println("6. Duplicate - Optimized: " + duplicate2);


        // 7. SECOND LARGEST DISTINCT ELEMENT

        int[] a2 = {10, 20, 5, 20, 8};

        // Brute Force
        int[] sorted = a2.clone();
        Arrays.sort(sorted);

        int largest = sorted[sorted.length - 1];
        int secondLargest1 = Integer.MIN_VALUE;
        boolean found1 = false;

        for (int i = sorted.length - 2; i >= 0; i--) {
            if (sorted[i] != largest) {
                secondLargest1 = sorted[i];
                found1 = true;
                break;
            }
        }

        if (found1) {
            System.out.println("7. Second Largest - Brute Force: " + secondLargest1);
        } else {
            System.out.println("7. Second Largest - Brute Force: Not Found");
        }

        // Optimized
        int largest2 = Integer.MIN_VALUE;
        int secondLargest2 = Integer.MIN_VALUE;

        for (int num : a2) {
            if (num > largest2) {
                secondLargest2 = largest2;
                largest2 = num;
            } else if (num < largest2 && num > secondLargest2) {
                secondLargest2 = num;
            }
        }

        if (secondLargest2 == Integer.MIN_VALUE) {
            System.out.println("7. Second Largest - Optimized: Not Found");
        } else {
            System.out.println("7. Second Largest - Optimized: " + secondLargest2);
        }


        // 8. FIND MISSING NUMBER FROM 1 TO N

        int[] a3 = {1, 2, 4, 5};
        int n = 5;

        // Brute Force
        int missing1 = -1;

        for (int i = 1; i <= n; i++) {
            boolean found = false;

            for (int j = 0; j < a3.length; j++) {
                if (a3[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                missing1 = i;
                break;
            }
        }

        System.out.println("8. Missing Number - Brute Force: " + missing1);

        // Optimized
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : a3) {
            actualSum += num;
        }

        int missing2 = expectedSum - actualSum;

        System.out.println("8. Missing Number - Optimized: " + missing2);


        // 9. FIRST REPEATING ELEMENT

        int[] a4 = {10, 5, 3, 4, 3, 5, 6};

        // Brute Force
        int repeating1 = -1;

        for (int i = 0; i < a4.length; i++) {
            for (int j = i + 1; j < a4.length; j++) {
                if (a4[i] == a4[j]) {
                    repeating1 = a4[i];
                    break;
                }
            }

            if (repeating1 != -1) {
                break;
            }
        }

        System.out.println("9. First Repeating - Brute Force: " + repeating1);

        // Optimized
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : a4) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int repeating2 = -1;

        for (int num : a4) {
            if (map.get(num) > 1) {
                repeating2 = num;
                break;
            }
        }

        System.out.println("9. First Repeating - Optimized: " + repeating2);


        // 10. FREQUENCY OF A GIVEN ELEMENT

        int[] a5 = {1, 2, 3, 2, 4, 2, 5};
        int target = 2;

        // Brute Force
        int count1 = 0;

        for (int num : a5) {
            if (num == target) {
                count1++;
            }
        }

        System.out.println("10. Frequency - Brute Force: " + count1);

        // Optimized
        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : a5) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        int count2 = frequency.getOrDefault(target, 0);

        System.out.println("10. Frequency - Optimized: " + count2);
    }
}
