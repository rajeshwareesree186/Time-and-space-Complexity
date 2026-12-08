
import java.util.*;

class Part3 {

    public static void main(String[] args) {

        // 11. MOVE ALL ZEROS TO END

        int[] a1 = {0, 1, 0, 3, 12};

        // Brute Force
        int[] result1 = new int[a1.length];
        int index1 = 0;

        for (int num : a1) {
            if (num != 0) {
                result1[index1++] = num;
            }
        }

        System.out.println("11. Move Zeros - Brute Force: "
                + Arrays.toString(result1));

        // Optimized - Two Pointers
        int[] a2 = {0, 1, 0, 3, 12};
        int index2 = 0;

        for (int i = 0; i < a2.length; i++) {
            if (a2[i] != 0) {
                int temp = a2[index2];
                a2[index2] = a2[i];
                a2[i] = temp;
                index2++;
            }
        }

        System.out.println("11. Move Zeros - Optimized: "
                + Arrays.toString(a2));


        // 12. REVERSE AN ARRAY

        int[] a3 = {1, 2, 3, 4, 5};

        // Brute Force
        int[] reverse1 = new int[a3.length];
        int index3 = 0;

        for (int i = a3.length - 1; i >= 0; i--) {
            reverse1[index3] = a3[i];
            index3++;
        }

        System.out.println("12. Reverse - Brute Force: "
                + Arrays.toString(reverse1));

        // Optimized - Two Pointers
        int[] a4 = {1, 2, 3, 4, 5};

        int left = 0;
        int right = a4.length - 1;

        while (left < right) {
            int temp = a4[left];
            a4[left] = a4[right];
            a4[right] = temp;

            left++;
            right--;
        }

        System.out.println("12. Reverse - Optimized: "
                + Arrays.toString(a4));


        // 13. REMOVE DUPLICATES FROM SORTED ARRAY

        int[] a5 = {1, 1, 2, 2, 3, 4, 4, 5};

        // Brute Force
        int[] unique1 = new int[a5.length];
        int count1 = 0;

        for (int i = 0; i < a5.length; i++) {
            boolean exists = false;

            for (int j = 0; j < count1; j++) {
                if (a5[i] == unique1[j]) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                unique1[count1] = a5[i];
                count1++;
            }
        }

        System.out.print("13. Remove Duplicates - Brute Force: ");

        for (int i = 0; i < count1; i++) {
            System.out.print(unique1[i] + " ");
        }

        System.out.println();

        // Optimized - Two Pointers
        int[] a6 = {1, 1, 2, 2, 3, 4, 4, 5};

        int count2 = 0;

        for (int i = 1; i < a6.length; i++) {
            if (a6[i] != a6[count2]) {
                count2++;
                a6[count2] = a6[i];
            }
        }

        System.out.print("13. Remove Duplicates - Optimized: ");

        for (int i = 0; i <= count2; i++) {
            System.out.print(a6[i] + " ");
        }

        System.out.println();


        // 14. INTERSECTION OF TWO ARRAYS

        int[] a7 = {1, 2, 2, 3, 4};
        int[] b1 = {2, 2, 3, 5};

        // Brute Force
        ArrayList<Integer> intersection1 = new ArrayList<>();

        for (int i = 0; i < a7.length; i++) {
            for (int j = 0; j < b1.length; j++) {
                if (a7[i] == b1[j] &&
                        !intersection1.contains(a7[i])) {

                    intersection1.add(a7[i]);
                    break;
                }
            }
        }

        System.out.println("14. Intersection - Brute Force: "
                + intersection1);

        // Optimized - HashSet
        HashSet<Integer> set = new HashSet<>();

        for (int num : b1) {
            set.add(num);
        }

        ArrayList<Integer> intersection2 = new ArrayList<>();
        HashSet<Integer> added = new HashSet<>();

        for (int num : a7) {
            if (set.contains(num) && added.add(num)) {
                intersection2.add(num);
            }
        }

        System.out.println("14. Intersection - Optimized: "
                + intersection2);


        // 15. MERGE TWO SORTED ARRAYS

        int[] a8 = {1, 3, 5};
        int[] b2 = {2, 4, 6};

        // Brute Force
        int[] merge1 = new int[a8.length + b2.length];

        int index4 = 0;

        for (int num : a8) {
            merge1[index4++] = num;
        }

        for (int num : b2) {
            merge1[index4++] = num;
        }

        Arrays.sort(merge1);

        System.out.println("15. Merge - Brute Force: "
                + Arrays.toString(merge1));

        // Optimized - Two Pointers
        int[] merge2 = new int[a8.length + b2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a8.length && j < b2.length) {

            if (a8[i] < b2[j]) {
                merge2[k++] = a8[i++];
            } else {
                merge2[k++] = b2[j++];
            }
        }

        while (i < a8.length) {
            merge2[k++] = a8[i++];
        }

        while (j < b2.length) {
            merge2[k++] = b2[j++];
        }

        System.out.println("15. Merge - Optimized: "
                + Arrays.toString(merge2));
    }
}
