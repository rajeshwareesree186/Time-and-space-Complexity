
public class Main {
    public static void main(String[] args) {

        // 1. Print all possible pairs from two different arrays

        int a[] = {1, 2, 3};
        int b[] = {4, 5, 6};

        System.out.println("1. Pairs from two arrays:");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                System.out.println(a[i] + " " + b[j]);
            }
        }


        // 2. Square pattern using stars

        int n = 4;

        System.out.println("\n2. Square star pattern:");

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }


        // 3. Count pairs whose sum equals target

        int arr[] = {1, 2, 3, 4, 5};
        int target = 6;
        int count = 0;

        System.out.println("\n3. Pairs with target sum:");

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " + " + arr[j]);
                    count++;
                }
            }
        }

        System.out.println("Total pairs: " + count);


        // 4. Number pattern

        int rows = 3;

        System.out.println("\n4. Number pattern:");

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(j + " ");
            }
        }
        System.out.println();


        // 5. Compare every element and print matching elements

        int nums[] = {10, 20, 30, 10, 40, 20};

        System.out.println("\n5. Matching elements:");

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    System.out.println(nums[i]);
                }
            }
        }
    }
}
