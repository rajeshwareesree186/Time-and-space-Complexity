

public class Part5 {
    public static void main(String[] args) {

        // 21. Check whether two strings are anagrams

        String s1 = "listen";
        String s2 = "silent";

        // Brute Force
        boolean anagram1 = true;

        if (s1.length() != s2.length()) {
            anagram1 = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {
                int count1 = 0;
                int count2 = 0;

                for (int j = 0; j < s1.length(); j++) {
                    if (s1.charAt(i) == s1.charAt(j)) {
                        count1++;
                    }

                    if (s1.charAt(i) == s2.charAt(j)) {
                        count2++;
                    }
                }

                if (count1 != count2) {
                    anagram1 = false;
                    break;
                }
            }
        }

        System.out.println("21. Anagram - Brute Force: " + anagram1);

        // Optimized
        boolean anagram2 = true;
        int[] freq = new int[65536];

        if (s1.length() != s2.length()) {
            anagram2 = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {
                freq[s1.charAt(i)]++;
                freq[s2.charAt(i)]--;
            }

            for (int i = 0; i < freq.length; i++) {
                if (freq[i] != 0) {
                    anagram2 = false;
                    break;
                }
            }
        }

        System.out.println("21. Anagram - Optimized: " + anagram2);


        // 22. First non-repeating character

        String str = "swiss";
        char first1 = '\0';

        // Brute Force
        for (int i = 0; i < str.length(); i++) {
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count == 1) {
                first1 = str.charAt(i);
                break;
            }
        }

        System.out.println("22. First Non-Repeating - Brute Force: " +
                (first1 == '\0' ? "Not Found" : first1));

        // Optimized
        int[] frequency = new int[65536];
        char first2 = '\0';

        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }

        for (int i = 0; i < str.length(); i++) {
            if (frequency[str.charAt(i)] == 1) {
                first2 = str.charAt(i);
                break;
            }
        }

        System.out.println("22. First Non-Repeating - Optimized: " +
                (first2 == '\0' ? "Not Found" : first2));


        // 23. Count vowels in a string

        String vowelStr = "education";
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        int vowelCount1 = 0;

        // Brute Force
        for (int i = 0; i < vowelStr.length(); i++) {
            char ch = Character.toLowerCase(vowelStr.charAt(i));

            for (int j = 0; j < vowels.length; j++) {
                if (ch == vowels[j]) {
                    vowelCount1++;
                    break;
                }
            }
        }

        System.out.println("23. Vowel Count - Brute Force: " + vowelCount1);

        // Optimized
        int vowelCount2 = 0;

        for (int i = 0; i < vowelStr.length(); i++) {
            char ch = Character.toLowerCase(vowelStr.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                vowelCount2++;
            }
        }

        System.out.println("23. Vowel Count - Optimized: " + vowelCount2);


        // 24. Remove duplicate characters

        String duplicateStr = "programming";
        StringBuilder result1 = new StringBuilder();

        // Brute Force
        for (int i = 0; i < duplicateStr.length(); i++) {
            char ch = duplicateStr.charAt(i);
            boolean found = false;

            for (int j = 0; j < result1.length(); j++) {
                if (ch == result1.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result1.append(ch);
            }
        }

        System.out.println("24. Remove Duplicates - Brute Force: " + result1);

        // Optimized
        boolean[] visited = new boolean[65536];
        StringBuilder result2 = new StringBuilder();

        for (int i = 0; i < duplicateStr.length(); i++) {
            char ch = duplicateStr.charAt(i);

            if (!visited[ch]) {
                result2.append(ch);
                visited[ch] = true;
            }
        }

        System.out.println("24. Remove Duplicates - Optimized: " + result2);


        // 25. Check whether a string is palindrome

        String palindromeStr = "madam";

        // Brute Force
        String reverse = new StringBuilder(palindromeStr).reverse().toString();
        boolean palindrome1 = palindromeStr.equals(reverse);

        System.out.println("25. Palindrome - Brute Force: " + palindrome1);

        // Optimized
        int left = 0;
        int right = palindromeStr.length() - 1;
        boolean palindrome2 = true;

        while (left < right) {
            if (palindromeStr.charAt(left) != palindromeStr.charAt(right)) {
                palindrome2 = false;
                break;
            }

            left++;
            right--;
        }

        System.out.println("25. Palindrome - Optimized: " + palindrome2);
    }
}
