import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Find Negative Number
        System.out.println("=== Find Negative Number ===");
        System.out.print("Introdu un numar: ");
        int number = scanner.nextInt();
        if (number < 0) {
            System.out.println(number + " este negativ.");
        } else {
            System.out.println(number + " nu este negativ.");
        }

        // 2. Find if Palindrome
        System.out.println("\n=== Find if Palindrome ===");
        System.out.print("Introdu un cuvant: ");
        String word = scanner.next();
        String reversed = new StringBuilder(word).reverse().toString();
        if (word.equalsIgnoreCase(reversed)) {
            System.out.println("\"" + word + "\" este palindrom.");
        } else {
            System.out.println("\"" + word + "\" nu este palindrom.");
        }

        // 3. Count Char Occurrences
        System.out.println("\n=== Count Char Occurrences ===");
        System.out.print("Introdu un text: ");
        scanner.nextLine(); // consumă newline rămas
        String text = scanner.nextLine();
        System.out.print("Introdu caracterul de cautat: ");
        char ch = scanner.next().charAt(0);
        int count = 0;
        for (char c : text.toCharArray()) {
            if (c == ch) count++;
        }
        System.out.println("Caracterul '" + ch + "' apare de " + count + " ori.");

        // 4. Find Max from Array
        System.out.println("\n=== Find Max from Array ===");
        System.out.print("Introdu numarul de elemente: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.print("Introdu elementele: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) max = arr[i];
        }
        System.out.println("Maximul din array este: " + max);

        scanner.close();
    }
}