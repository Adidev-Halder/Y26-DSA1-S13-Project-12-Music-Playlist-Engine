import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose mode:");
        System.out.println("1. Preset inputs");
        System.out.println("2. Custom inputs");
        System.out.print("Enter choice (1 or 2): ");

        int choice = scanner.nextInt();

        int[] history;
        int n;
        int k;

        if (choice == 1) {
            // Preset version
            history = new int[]{4, 2, 4, 7, 9, 2, 4, 7};
            n = 7;
            k = 3;
        } else if (choice == 2) {
            // Custom input version
            System.out.print("Enter number of songs in history: ");
            int len = scanner.nextInt();
            history = new int[len];
            System.out.println("Enter song IDs:");
            for (int i = 0; i < len; i++) {
                history[i] = scanner.nextInt();
            }

            System.out.print("Enter n for party elimination: ");
            n = scanner.nextInt();
            System.out.print("Enter k for party elimination: ");
            k = scanner.nextInt();
        } else {
            System.out.println("Invalid choice.");
            scanner.close();
            return;
        }

        // M1: Most Played Song
        M1_MostPlayedSong.Result m1 = M1_MostPlayedSong.solveWithArray(history);
        System.out.println("M1: most frequent=" + m1.mostFrequent
                + " (count " + m1.count + "), distinct=" + m1.distinct);

        // M2: Party Elimination Game
        int winner = M2_PartyElimination.josephusRecursive(n, k);
        System.out.println("M2: n=" + n + ", k=" + k + " -> winner=" + winner);

        scanner.close();
    }
}