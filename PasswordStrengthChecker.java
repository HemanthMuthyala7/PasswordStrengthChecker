import java.util.Scanner;
import java.util.regex.Pattern;

public class PasswordStrengthChecker {

    private static final Pattern LOWERCASE = Pattern.compile(".*[a-z].*");
    private static final Pattern UPPERCASE = Pattern.compile(".*[A-Z].*");
    private static final Pattern DIGIT     = Pattern.compile(".*[0-9].*");
    private static final Pattern SPECIAL   = Pattern.compile(".*[^a-zA-Z0-9].*");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        int score = calculateScore(password);
        String strength = classify(score);

        System.out.println("\nPassword: " + password);
        System.out.println("Score   : " + score + " / 10");
        System.out.println("Strength: " + strength);

        sc.close();
    }

    // Calculate score based on criteria
    public static int calculateScore(String password) {
        if (password == null) return 0;

        int score = 0;
        int length = password.length();

        // Length score (0–4)
        if (length >= 8 && length <= 10) {
            score += 2;
        } else if (length >= 11 && length <= 14) {
            score += 3;
        } else if (length >= 15) {
            score += 4;
        } else if (length >= 6) { // 6–7
            score += 1;
        }
        // Character–type scores (0–6 total)
        if (LOWERCASE.matcher(password).matches()) score += 1;
        if (UPPERCASE.matcher(password).matches()) score += 1;
        if (DIGIT.matcher(password).matches())     score += 2;
        if (SPECIAL.matcher(password).matches())   score += 2;

        return score;
    }

    // Convert numeric score to label
    public static String classify(int score) {
        if (score <= 2) {
            return "Very Weak";
        } else if (score <= 4) {
            return "Weak";
        } else if (score <= 6) {
            return "Medium";
        } else if (score <= 8) {
            return "Strong";
        } else {
            return "Very Strong";
        }
    }
}
