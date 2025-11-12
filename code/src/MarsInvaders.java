import java.util.Random; // import the Random class
import java.util.Scanner; // import the Scanner class

public class MarsInvaders {
    public static void main(String[] args) {
        // Create Scanner and Random
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        displayWelcome(); // Call the displayWelcome

        // Select difficulty level
        int difficulty = selectDifficulty(sc);

        // Select number of levels
        int totalLevels = selectLevels(sc);

        // Configure base parameters based on difficulty
        int baseRange = getBaseRange(difficulty);
        int maxAttempts = getMaxAttempts(difficulty);
        int rangeIncrement = getRangeIncrement(difficulty);

        // Play multiple levels
        boolean hasWonWar = playWar(totalLevels, baseRange, rangeIncrement, maxAttempts, sc, random);

        displayFinalResult(hasWonWar); // Display the final result
        sc.close(); // Close scanner
    }

    public static void displayWelcome() {
        // Presentation
        System.out.println("Welcome to the Mars Invaders game!");
        System.out.println("Martian aliens are trying to invade Earth, and you must discover their weak points.");
        System.out.println("Defeat all enemy waves to save humanity!");
    }

    public static int selectDifficulty(Scanner sc) {
        // Display difficulty menu
        System.out.println("\nSelect difficulty level:");
        System.out.println("1. Easy (starts 1-10, 8 attempts per level)");
        System.out.println("2. Normal (starts 1-20, 6 attempts per level)");
        System.out.println("3. Hard (starts 1-50, 5 attempts per level)");
        System.out.print("Enter your choice (1-3): ");

        int difficulty;
        // Validation loop for difficulty
        while (true) {
            difficulty = sc.nextInt();
            if (difficulty >= 1 && difficulty <= 3) {
                break; // Valid input, exit the while loop
            } else {
                System.out.print("ERROR: Choose 1, 2, or 3: ");
            }
        }

        return difficulty;
    }

    public static int selectLevels(Scanner sc) {
        // Ask for number of levels
        System.out.print("\nHow many enemy waves do you want to face? (1-10): ");

        int levels;
        // Validation loop for levels
        while (true) {
            levels = sc.nextInt();
            if (levels >= 1 && levels <= 10) {
                break; // Valid input, exit the while loop
            } else {
                System.out.print("ERROR: Choose between 1 and 10: ");
            }
        }

        return levels;
    }

    public static int getBaseRange(int difficulty) {
        // Return base range based on difficulty
        switch (difficulty) {
            case 1:
                return 10; // Easy
            case 2:
                return 20; // Normal
            case 3:
                return 50; // Hard
            default:
                return 20;
        }
    }

    public static int getRangeIncrement(int difficulty) {
        // Return range increment per level based on difficulty
        switch (difficulty) {
            case 1:
                return 5; // Easy: +5 per level
            case 2:
                return 10; // Normal: +10 per level
            case 3:
                return 20; // Hard: +20 per level
            default:
                return 10;
        }
    }

    public static int getMaxAttempts(int difficulty) {
        // Return max attempts based on difficulty (same for all levels)
        switch (difficulty) {
            case 1:
                return 8; // Easy
            case 2:
                return 6; // Normal
            case 3:
                return 5; // Hard
            default:
                return 6;
        }
    }

    public static boolean playWar(int totalLevels, int baseRange, int rangeIncrement, int maxAttempts, Scanner sc,
            Random random) {
        // Play through all levels
        for (int level = 1; level <= totalLevels; level++) {
            // Calculate current range for this level
            int currentRange = baseRange + (rangeIncrement * (level - 1));

            // Generate random number for this level
            int marsCrit = random.nextInt(currentRange) + 1;

            System.out.println("\nLEVEL " + level + " of " + totalLevels);

            // Play current level
            boolean hasWonLevel = playGame(marsCrit, maxAttempts, currentRange, sc);

            // If player loses, war is over
            if (!hasWonLevel) {
                displayLevelResult(false, marsCrit, level, totalLevels);
                return false; // War lost
            }

            // If player wins this level but there are more levels
            if (level < totalLevels) {
                System.out.println("\nLevel " + level + " completed! Preparing for next wave...");
            }
        }

        return true; // War won - all levels completed
    }

    public static boolean playGame(int marsCrit, int maxAttempts, int maxRange, Scanner sc) {
        int userAtk;
        boolean hasWon = false;

        System.out.println("Enter a number between 1 and " + maxRange + " in less than " + maxAttempts + " tries.\n");

        // Start loop
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.println("Attempt " + attempt + " - Let's try:");

            // Validation loop
            while (true) {
                userAtk = sc.nextInt();
                if (userAtk < 1 || userAtk > maxRange) {
                    System.out.println("ERROR: Number must be between 1 and " + maxRange + ". Try again:");
                } else {
                    break; // Valid input, exit the while loop
                }
            }

            // If/else interaction with user
            if (userAtk == marsCrit) {
                System.out.println("Congratulations! You hit the weak point!");
                System.out.println("You used " + attempt + " out of " + maxAttempts + " attempts.");
                hasWon = true;
                break;
            } else if (userAtk < marsCrit) {
                System.out.println("Too low! Try a higher number.");
            } else {
                System.out.println("Too high! Try a lower number.");
            }
        }

        return hasWon; // Return the result
    }

    public static void displayLevelResult(boolean hasWon, int marsCrit, int currentLevel, int totalLevels) {
        // Display result when losing a level
        if (!hasWon) {
            System.out.println("\nLevel " + currentLevel + " failed! You used all your attempts.");
            System.out.println("The Martian aliens have broken through your defenses!");
            System.out.println("\"Our weak point was " + marsCrit + ".\"");
        }
    }

    public static void displayFinalResult(boolean hasWonWar) {
        // Display final war result
        if (hasWonWar) {
            System.out.println("\nVICTORY! Earth is saved!");
            System.out.println("You defeated all Martian waves!");
            System.out.println("Humanity will remember your heroism!");
        } else {
            System.out.println("\nDEFEAT! Earth has fallen!");
            System.out.println("The Martian invasion was successful.");
            System.out.println("Better luck next time, commander...");
        }
    }
}