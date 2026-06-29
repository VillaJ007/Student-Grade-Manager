import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {

        boolean running = true;

        Scanner scanner = new Scanner(System.in);
        ArrayList<Course> courses = new ArrayList<>();
        loadCourses(courses);

        while (running) {
            System.out.println("Choose an option:");
            System.out.println("1. Add a course");
            System.out.println("2. View all courses");
            System.out.println("3. Calculate GPA");
            System.out.println("4. Save courses");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter course name: ");
                scanner.nextLine();
                String name = scanner.nextLine();

                double homework = getValidScore(scanner, "Enter homework average: ");
                double exams = getValidScore(scanner, "Enter exam average: ");
                double finalExam = getValidScore(scanner, "Enter final exam grade: ");
                int credits = getValidCredits(scanner);

                Course course = new Course(name, homework, exams, finalExam, credits);
                courses.add(course);

                System.out.println("Course added!");

            } else if (choice == 2) {
                if (courses.isEmpty()) {
                    System.out.println("No courses added yet.");
                } else {
                    for (int i = 0; i < courses.size(); i++) {
                        Course c = courses.get(i);

                        double grade = c.calculateFinalGrade();

                        System.out.printf("%s: %.2f (%s)\n", c.name, grade, c.getLetterGrade());
                    }
                }
            } else if (choice == 3) {
                if (courses.isEmpty()) {
                    System.out.println("No courses available.");
                } else {
                    double totalPoints = 0;
                    int totalCredits = 0;

                    for (Course c : courses) {
                        totalPoints += c.getGradePoints() * c.credits;
                        totalCredits += c.credits;
                    }
                    double gpa = totalPoints / totalCredits;

                    System.out.printf("Your GPA is: %.2f\n", gpa);
                }
            } else if (choice == 4) {
                saveCourses(courses);
            } else if (choice == 5) {
                running = false;
                System.out.println("Goodbye!");
            }
            System.out.println("\n");
        }
        scanner.close();
    }
    

    public static double neededFinal(double targetGrade, double homework, double exams) {
        return (targetGrade - (homework * 0.40) - (exams * 0.35)) / 0.25;
    }

    public static double getValidScore(Scanner scanner, String prompt) {
        
        while (true) {
            System.out.print(prompt);

            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                if (value >= 0 && value <= 100) {
                    return value;
                } else {
                    System.out.println("Invalid input. Enter a value between 0 and 100.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next();
            }
        }
    }

    public static int getValidCredits(Scanner scanner) {
        while (true) {
            System.out.print("Enter credit hours: ");
            if (scanner.hasNextInt()) {
                int credits = scanner.nextInt();
                if (credits > 0 && credits <= 6) {
                    return credits;
                } else {
                    System.out.println("Invalid input. Enter credit hours between 1 and 6.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next();
            }
        }
    }

    public static void saveCourses(ArrayList<Course> courses) {
        try {
            FileWriter writer = new FileWriter("courses.txt");

            for (Course c : courses) {
                writer.write(c.name + "," + c.homework + "," + c.exams + "," + c.finalExam + "," + c.credits + "\n");
            }
            writer.close();
            System.out.println("Courses saved successfully.");
        } catch (IOException e) {
            System.out.println("Something went wrong while saving courses.");
        }
    }

    public static void loadCourses(ArrayList<Course> courses) {
        try {
            File file = new File("courses.txt");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                String name = parts[0];
                double homework = Double.parseDouble(parts[1]);
                double exams = Double.parseDouble(parts[2]);
                double finalExam = Double.parseDouble(parts[3]);
                int credits = Integer.parseInt(parts[4]);

                Course course = new Course(name, homework, exams, finalExam, credits);
                courses.add(course);
            }
            fileScanner.close();
            System.out.println("Courses loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved course file found.");
        }
    }
}
