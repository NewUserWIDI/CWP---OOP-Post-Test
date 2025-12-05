package posttest2;


/**
 * Utility class for analyzing score arrays and classifying them.
 */
public class ScoreAnalyzer {

    public String classifyResult(int[] scores) {
        if (scores == null || scores.length == 0)
            return "Poor";

        int total = 0;

        for (int score : scores) {
            if (score >= 0 && score <= 100)
                total += score;
        }

        double avg = (double) total / scores.length;

        if (avg >= 85) return "Excellent";
        if (avg >= 70) return "Good";
        if (avg >= 55) return "Fair";
        return "Poor";
    }
}
