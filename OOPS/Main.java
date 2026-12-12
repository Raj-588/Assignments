// Main.java
public class Main {
    public static void main(String[] args) {
        // 1. The example from the brief
        StudentReportCard rahul = new StudentReportCard("Rahul++", 101);
        rahul.setMathScore(85);
        rahul.setScienceScore(72);
        rahul.setEnglishScore(90);
        rahul.printReportCard();

        // 2. Invalid scores are rejected and the old values are kept
        System.out.println("\nTrying invalid scores for Rahul++:");
        rahul.setMathScore(150);
        rahul.setScienceScore(-5);
        rahul.setEnglishScore(Double.NaN);
        System.out.println("Math is still " + rahul.getMathScore()
                + ", Science is still " + rahul.getScienceScore()
                + ", English is still " + rahul.getEnglishScore());

        // 3. The edges of the range (0 and 100) are allowed
        System.out.println();
        StudentReportCard priya = new StudentReportCard("Priya", 102);
        priya.setMathScore(100);
        priya.setScienceScore(0);
        priya.setEnglishScore(80);
        priya.printReportCard();

        // 4. One student for each of the other grades
        System.out.println();
        StudentReportCard amit = new StudentReportCard("Amit", 103);
        amit.setMathScore(45);
        amit.setScienceScore(40);
        amit.setEnglishScore(38);
        amit.printReportCard();

        System.out.println();
        StudentReportCard neha = new StudentReportCard("Neha", 104);
        neha.setMathScore(30);
        neha.setScienceScore(25);
        neha.setEnglishScore(50);
        neha.printReportCard();

        // 5. Fields are private, so this line would not compile:
        // rahul.mathScore = 500;
        System.out.println("\nRead through getters: " + rahul.getName()
                + " (roll " + rahul.getRollNumber() + ") has grade " + rahul.getGrade());
    }
}
