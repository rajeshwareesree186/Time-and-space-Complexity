
import java.util.*;

public class Part4 {

    // 16. Pair with given sum - Brute Force
    static int[] pairSumBrute(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{arr[i], arr[j]};
                }
            }
        }
        return new int[]{};
    }

    // 16. Pair with given sum - Optimized
    static long[] pairSumOptimized(int[] arr, int target) {
        HashSet<Long> set = new HashSet<>();

        for (int num : arr) {
            long complement = (long) target - num;

            if (set.contains(complement)) {
                return new long[]{complement, num};
            }

            set.add((long) num);
        }
        return new long[]{};
    }

    // 17. Pair with given difference - Brute Force
    static boolean pairDifferenceBrute(int[] arr, int k) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (Math.abs((long) arr[i] - arr[j]) == Math.abs((long) k)) {
                    return true;
                }
            }
        }
        return false;
    }

    // 17. Pair with given difference - Optimized
    static boolean pairDifferenceOptimized(int[] arr, int k) {
        HashSet<Long> set = new HashSet<>();
        long difference = Math.abs((long) k);

        for (int num : arr) {
            if (set.contains((long) num + difference) ||
                set.contains((long) num - difference)) {
                return true;
            }

            set.add((long) num);
        }
        return false;
    }

    // 18. Maximum sum of two elements - Brute Force
    static long maxPairSumBrute(int[] arr) {
        long max = Long.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                long sum = (long) arr[i] + arr[j];

                if (sum > max) {
                    max = sum;
                }
            }
        }
        return max;
    }

    // 18. Maximum sum of two elements - Optimized
    static long maxPairSumOptimized(int[] arr) {
        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest) {
                secondLargest = num;
            }
        }

        return largest + secondLargest;
    }

    // 19. Maximum subarray sum - Brute Force
    static long maxSubarrayBrute(int[] arr) {
        long max = Long.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            long sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];

                if (sum > max) {
                    max = sum;
                }
            }
        }
        return max;
    }

    // 19. Maximum subarray sum - Optimized (Kadane's Algorithm)
    static long maxSubarrayOptimized(int[] arr) {
        long currentSum = arr[0];
        long maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    // 20. Equilibrium index - Brute Force
    static int equilibriumBrute(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            long leftSum = 0;
            long rightSum = 0;

            for (int j = 0; j < i; j++) {
                leftSum += arr[j];
            }

            for (int j = i + 1; j < arr.length; j++) {
                rightSum += arr[j];
            }

            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
    }

    // 20. Equilibrium index - Optimized
    static int equilibriumOptimized(int[] arr) {
        long totalSum = 0;
        long leftSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        for (int i = 0; i < arr.length; i++) {
            long rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                return i;
            }

            leftSum += arr[i];
        }

        return -1;
    }

    public static void main(String[] args) {

        // Question 16
        int[] a1 = {2, 7, 11, 15};
        int target = 9;

        System.out.println("16. Pair Sum - Brute Force: " +
                Arrays.toString(pairSumBrute(a1, target)));

        System.out.println("16. Pair Sum - Optimized: " +
                Arrays.toString(pairSumOptimized(a1, target)));

        // Question 17
        int[] a2 = {5, 20, 3, 2, 50, 80};
        int k = 78;

        System.out.println("17. Pair Difference - Brute Force: " +
                pairDifferenceBrute(a2, k));

        System.out.println("17. Pair Difference - Optimized: " +
                pairDifferenceOptimized(a2, k));

        // Question 18
        int[] a3 = {10, 34, 23, 45, 6};

        System.out.println("18. Maximum Pair Sum - Brute Force: " +
                maxPairSumBrute(a3));

        System.out.println("18. Maximum Pair Sum - Optimized: " +
                maxPairSumOptimized(a3));

        // Question 19
        int[] a4 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println("19. Maximum Subarray Sum - Brute Force: " +
                maxSubarrayBrute(a4));

        System.out.println("19. Maximum Subarray Sum - Optimized: " +
                maxSubarrayOptimized(a4));

        // Question 20
        int[] a5 = {1, 3, 5, 2, 2};

        System.out.println("20. Equilibrium Index - Brute Force: " +
                equilibriumBrute(a5));

        System.out.println("20. Equilibrium Index - Optimized: " +
                equilibriumOptimized(a5));
    }
}
