// StudentReportCard.java
public class StudentReportCard {
    // private fields: only this class can read or change them directly
    private String name;
    private int rollNumber;
    private double mathScore;
    private double scienceScore;
    private double englishScore;

    // Constructor: scores start at 0.0 until they are set
    public StudentReportCard(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public double getMathScore() {
        return mathScore;
    }

    public double getScienceScore() {
        return scienceScore;
    }

    public double getEnglishScore() {
        return englishScore;
    }

    // Setters: the score is only updated if it is valid
    public void setMathScore(double mathScore) {
        if (isValidScore(mathScore, "Math")) {
            this.mathScore = mathScore;
        }
    }

    public void setScienceScore(double scienceScore) {
        if (isValidScore(scienceScore, "Science")) {
            this.scienceScore = scienceScore;
        }
    }

    public void setEnglishScore(double englishScore) {
        if (isValidScore(englishScore, "English")) {
            this.englishScore = englishScore;
        }
    }

    // Written as "inside the range" so NaN is rejected too (every comparison with NaN is false)
    private boolean isValidScore(double score, String subject) {
        if (score >= 0 && score <= 100) {
            return true;
        }
        System.out.println("Error: " + subject + " score " + score
                + " is invalid. It must be between 0 and 100. Score not updated.");
        return false;
    }

    // Average of the three scores
    public double getPercentage() {
        return (mathScore + scienceScore + englishScore) / 3;
    }

    public String getGrade() {
        double percentage = getPercentage();
        if (percentage >= 80) {
            return "A";
        } else if (percentage >= 60) {
            return "B";
        } else if (percentage >= 40) {
            return "C";
        } else {
            return "F";
        }
    }

    public void printReportCard() {
        System.out.println("=== Report Card ===");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Math: " + mathScore);
        System.out.println("Science: " + scienceScore);
        System.out.println("English: " + englishScore);
        System.out.println("Percentage: " + String.format("%.2f", getPercentage()) + "%");
        System.out.println("Grade: " + getGrade());
        System.out.println("===================");
    }
}
