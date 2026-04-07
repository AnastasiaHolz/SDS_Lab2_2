import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = "Hello world\nJava is great\nProgramming is fun";

        System.out.print("Enter option (0 - delete, 1 - insert): ");
        int option = scanner.nextInt();

        System.out.print("Enter character: ");
        char symbol = scanner.next().charAt(0);

        System.out.print("Enter k (position): ");
        int k = scanner.nextInt();

        System.out.println("\nInitial text:");
        System.out.println(text);

        String[] lines = text.split("\n");

        for (int i = 0; i < lines.length; i++) {
            if (option == 0) {
                lines[i] = lines[i].replace(Character.toString(symbol), "");
            } else if (option == 1) {
                if (k >= 0 && k < lines[i].length()) {
                    lines[i] = lines[i].substring(0, k + 1) +
                               symbol +
                               lines[i].substring(k + 1);
                }
            }
        }

        String result = String.join("\n", lines);

        System.out.println("\nInput data:");
        System.out.println("Option: " + option);
        System.out.println("Character: " + symbol);
        System.out.println("k: " + k);

        System.out.println("\nModified text:");
        System.out.println(result);
    }
}