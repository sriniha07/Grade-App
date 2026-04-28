public class GradeCalculator {

    public String calculateGrade(int m1, int m2, int m3) {
        int total = m1 + m2 + m3;
        double avg = total / 3.0;

        if (avg >= 90) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 50) return "C";
        else return "Fail";
    }
}