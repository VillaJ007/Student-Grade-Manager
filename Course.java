public class Course {

    String name;
    double homework;
    double exams;
    double finalExam;
    int credits;

    // Constructor
    public Course(String name, double homework, double exams, double finalExam, int credits) {
        this.name = name;
        this.homework = homework;
        this.exams = exams;
        this.finalExam = finalExam;
        this.credits = credits;
    }

    public double calculateFinalGrade() {
        return (homework * 0.40) + (exams * 0.35) + (finalExam * 0.25);
    }

    public String getLetterGrade() {
        double grade = calculateFinalGrade();

        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    public double getGradePoints() {
        double grade = calculateFinalGrade();

        if (grade >= 90) return 4.0;
        else if (grade >= 80) return 3.0;
        else if (grade >= 70) return 2.0;
        else if (grade >= 60) return 1.0;
        else return 0.0;
        
    }
}
