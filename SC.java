
public class SC {
    public static void main(String[] args) {

        // 1. Create an array and store numbers from 1 to N

        int n = 5;
        int arr[] = new int[n];

        System.out.println("1. Array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
            System.out.print(arr[i] + " ");
        }


        // 2. Copy all elements from one array to another

        int original[] = {10, 20, 30, 40, 50};
        int copy[] = new int[original.length];

        System.out.println("\n\n2. Copied array:");

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
            System.out.print(copy[i] + " ");
        }


        // 3. Sum of array elements using for loop

        int numbers[] = {10, 20, 30, 40, 50};
        int sum = 0;

        System.out.println("\n\n3. Sum of array elements:");

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        System.out.println(sum);


        // 4. Print numbers from N to 1 using for loop

        int num = 5;

        System.out.println("\n4. Numbers from N to 1:");

        for (int i = num; i >= 1; i--) {
            System.out.println(i);
        }


        // 5. Generate N x N matrix and print all elements

        int size = 3;
        int matrix[][] = new int[size][size];
        int value = 1;

        System.out.println("\n5. N x N Matrix:");

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = value;
                value++;
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }
}
