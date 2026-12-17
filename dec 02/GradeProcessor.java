
class GradeProcessor {
    public static void main(String[] args) {
        int marks[][] = {
            {90, 85, 95},
            {70, 65, 80},
            {35, 30, 40},
            {35, 35, 35}
        };
        double w1 = 0.4, w2 = 0.3, w3 = 0.3;
        for (int i = 0; i < 4; i++) {
            double avg = marks[i][0] * w1
                       + marks[i][1] * w2
                       + marks[i][2] * w3;
            String grade = avg >= 90 ? "A" :
                           avg >= 75 ? "B" :
                           avg >= 60 ? "C" : "F";
            boolean pass =
                avg >= 40 &&
                (marks[i][0] >= 35 ||
                 marks[i][1] >= 35 ||
                 marks[i][2] >= 35) &&
                ((marks[i][0] >= 35 ? 1 : 0) +
                 (marks[i][1] >= 35 ? 1 : 0) +
                 (marks[i][2] >= 35 ? 1 : 0) >= 2);
            System.out.println("Student " + (i + 1));
            System.out.println("Average: " + avg);
            System.out.println("Grade: " + grade);
            System.out.println("Pass: " + pass);
            System.out.println();
        }
    }
}
