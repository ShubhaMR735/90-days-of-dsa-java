import java.util.Scanner;

public class Main {

    public static char nextGreatestLetter(char[] letters, char target) {

        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < letters[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return letters[start % letters.length];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of letters: ");
        int n = sc.nextInt();

        char[] letters = new char[n];

        System.out.println("Enter the sorted letters:");
        for (int i = 0; i < n; i++) {
            letters[i] = sc.next().charAt(0);
        }

        System.out.print("Enter target character: ");
        char target = sc.next().charAt(0);

        char result = nextGreatestLetter(letters, target);

        System.out.println("Next greatest letter: " + result);

        sc.close();
    }
}