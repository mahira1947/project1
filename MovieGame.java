import java.util.Scanner;
import java.util.Random;

public class MovieGame {

    static boolean doubleScore = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;

        String[][] easy = {
                {"Kabali da!", "Kabali"},
                {"En vazhi thani vazhi.", "Padayappa"},
                {"Naan oru thadava sonna nooru thadava sonna madhiri.", "Baasha"}
        };

        String[][] medium = {
                {"Naa vandhutenu sollu! thirumba vandhutenu sollu!", "Leo"},
                {"Idhu eppadi irukku?", "Chandramukhi"},
                {"All is well.", "Nanban"}
        };

        String[][] hard = {
                {"Hakuna Matata","The Lion King"},
                {"Ava yen unna vendam nu solra theriyuma? Yena nee avaluku vendam daa!","Endrendum Punnagai"},
                {"Risk edukuradhu ellam enakku rusk saapdra madhiri.", "Billa"}
        };

        System.out.println("======================================");
        System.out.println("     MOVIE QUOTE GUESSING GAME");
        System.out.println("======================================");

        // EASY LEVEL
        System.out.println("\n🎬 EASY LEVEL");
        int easyScore = playLevel(sc, rand, easy);
        totalScore += easyScore;

        luckySpin(rand);

        if (easyScore < 4) {
            System.out.println("\n❌ Need at least 4 points to unlock Medium Level!");
            System.out.println("Final Score: " + totalScore);
            sc.close();
            return;
        }

        // MEDIUM LEVEL
        System.out.println("\n🎬 MEDIUM LEVEL");
        int mediumScore = playLevel(sc, rand, medium);

        if (doubleScore) {
            mediumScore *= 2;
            System.out.println("🔥 Double Score Applied!");
            doubleScore = false;
        }

        totalScore += mediumScore;

        luckySpin(rand);

        if (mediumScore < 4) {
            System.out.println("\n❌ Need at least 4 points to unlock Hard Level!");
            System.out.println("Final Score: " + totalScore);
            sc.close();
            return;
        }

        // HARD LEVEL
        System.out.println("\n🎬 HARD LEVEL");
        int hardScore = playLevel(sc, rand, hard);

        if (doubleScore) {
            hardScore *= 2;
            System.out.println("🔥 Double Score Applied!");
            doubleScore = false;
        }

        totalScore += hardScore;

        // FINAL RESULT
        System.out.println("\n======================================");
        System.out.println("🎉 GAME COMPLETED!");
        System.out.println("Final Score: " + totalScore);

        if (totalScore >= 20)
            System.out.println("🏆 Movie Master");
        else if (totalScore >= 12)
            System.out.println("🌟 Movie Expert");
        else
            System.out.println("👍 Good Player");

        System.out.println("======================================");

        sc.close();
    }

    public static int playLevel(Scanner sc, Random rand, String[][] data) {

        int score = 0;
        boolean[] used = new boolean[data.length];

        for (int q = 0; q < data.length; q++) {

            int index;

            do {
                index = rand.nextInt(data.length);
            } while (used[index]);

            used[index] = true;

            String quote = data[index][0];
            String movie = data[index][1];

            System.out.println("\nQuote: " + quote);

            boolean correct = false;

            // Only 3 Attempts
            for (int attempt = 1; attempt <= 3; attempt++) {

                if (attempt == 2) {
                    System.out.println("💡 Hint: Starts with '"
                            + movie.charAt(0)
                            + "' and has "
                            + movie.length()
                            + " letters.");
                }

                System.out.print("Attempt " + attempt + ": ");
                String answer = sc.nextLine();

                if (answer.equalsIgnoreCase(movie)) {

                    int points = 4 - attempt;

                    score += points;

                    System.out.println("✅ Correct!");
                    System.out.println("⭐ Points Earned: " + points);

                    correct = true;
                    break;

                } else {
                    System.out.println("❌ Wrong Answer!");
                }
            }

            if (!correct) {
                System.out.println("Correct Answer: " + movie);
            }
        }

        System.out.println("\n🏅 Level Score: " + score);
        return score;
    }

    public static void luckySpin(Random rand) {

        int spin = rand.nextInt(2) + 1;

        System.out.println("\n🎡 LUCKY SPIN 🎡");

        if (spin == 1) {
            System.out.println("🎁 Reward: Better luck next time!");
            System.out.println("(No bonus this spin)");
        } else {
            System.out.println("🔥 Reward: DOUBLE SCORE for next level!");
            doubleScore = true;
        }
    }
}