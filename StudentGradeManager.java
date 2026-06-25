import java.util.ArrayList;
import java.util.Scanner;
public class StudentGradeManager {
        public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        System.out.println("=========================================");
        System.out.println("   STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=========================================");
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter your choice: ");
            switch (choice) {
                case 1:
                    addStudent(scanner, gradeBook);
                    break;
                case 2:
                    addGrades(scanner, gradeBook);
                    break;
                case 3:
                    gradeBook.displayAllStudents();
                    break;
                case 4:
                    gradeBook.displayClassStatistics();
                    break;
                case 5:
                    gradeBook.displaySummaryReport();
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select an option from 1-6.\n");
            }
        }
        scanner.close();
    }
    private static void printMenu() {
        System.out.println("\n----------------- MENU -----------------");
        System.out.println("1. Add a new student");
        System.out.println("2. Enter/add grades for a student");
        System.out.println("3. View all students and their grades");
        System.out.println("4. Calculate class average / highest / lowest");
        System.out.println("5. Display full summary report");
        System.out.println("6. Exit");
        System.out.println("-----------------------------------------");
    }
    private static void addStudent(Scanner scanner, GradeBook gradeBook) {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.\n");
            return;
        }
        if (gradeBook.findStudent(name) != null) {
            System.out.println("A student named \"" + name + "\" already exists.\n");
            return;
        }
        gradeBook.addStudent(new Student(name));
        System.out.println("Student \"" + name + "\" added successfully.\n");
    }
    private static void addGrades(Scanner scanner, GradeBook gradeBook) {
        if (gradeBook.isEmpty()) {
            System.out.println("No students found. Please add a student first.\n");
            return;
        }
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        Student student = gradeBook.findStudent(name);

        if (student == null) {
            System.out.println("Student \"" + name + "\" not found.\n");
            return;
        }
        int count = readInt(scanner, "How many grades would you like to enter? ");
        for (int i = 1; i <= count; i++) {
            double grade = readDouble(scanner, "  Enter grade #" + i + " (0-100): ");
            while (grade < 0 || grade > 100) {
                System.out.println("  Grade must be between 0 and 100.");
                grade = readDouble(scanner, "  Enter grade #" + i + " (0-100): ");
            }
            student.addGrade(grade);
        }
        System.out.println("Grades recorded for \"" + name + "\".\n");
    }
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
class Student {
    private final String name;
    private final ArrayList<Double> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public ArrayList<Double> getGrades() {
        return grades;
    }
    public void addGrade(double grade) {
        grades.add(grade);
    }
    public boolean hasGrades() {
        return !grades.isEmpty();
    }
    public double getAverage() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.size();
    }
    public double getHighest() {
        if (grades.isEmpty()) return 0.0;
        double max = grades.get(0);
        for (double g : grades) if (g > max) max = g;
        return max;
    }
    public double getLowest() {
        if (grades.isEmpty()) return 0.0;
        double min = grades.get(0);
        for (double g : grades) if (g < min) min = g;
        return min;
    }
    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        return "F";
    }
}
class GradeBook {
    private final ArrayList<Student> students;

    public GradeBook() {
        this.students = new ArrayList<>();
    }
    public void addStudent(Student student) {
        students.add(student);
    }
    public boolean isEmpty() {
        return students.isEmpty();
    }
    public Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students have been added yet.\n");
            return;
        }
        System.out.println("\n--------- ALL STUDENTS ---------");
        for (Student s : students) {
            System.out.print("- " + s.getName() + ": ");
            if (!s.hasGrades()) {
                System.out.println("(no grades recorded)");
            } else {
                System.out.println(s.getGrades());
            }
        }
        System.out.println();
    }
    public void displayClassStatistics() {
        ArrayList<Double> allGrades = collectAllGrades();

        if (allGrades.isEmpty()) {
            System.out.println("No grades have been recorded yet.\n");
            return;
        }
        double sum = 0;
        double highest = allGrades.get(0);
        double lowest = allGrades.get(0);

        for (double g : allGrades) {
            sum += g;
            if (g > highest) highest = g;
            if (g < lowest) lowest = g;
        }
        double average = sum / allGrades.size();
        System.out.println("\n------- CLASS STATISTICS -------");
        System.out.printf("Total grades recorded: %d%n", allGrades.size());
        System.out.printf("Class average: %.2f%n", average);
        System.out.printf("Highest score: %.2f%n", highest);
        System.out.printf("Lowest score:  %.2f%n", lowest);
        System.out.println();
    }
    public void displaySummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students have been added yet.\n");
            return;
        }
        System.out.println("\n==================== SUMMARY REPORT ====================");
        System.out.printf("%-15s %-8s %-8s %-8s %-8s%n", "Name", "Average", "Highest", "Lowest", "Grade");
        System.out.println("----------------------------------------------------------");
        Student topStudent = null;
        Student lowStudent = null;
        for (Student s : students) {
            if (!s.hasGrades()) {
                System.out.printf("%-15s %-8s %-8s %-8s %-8s%n", s.getName(), "-", "-", "-", "-");
                continue;
            }
            System.out.printf("%-15s %-8.2f %-8.2f %-8.2f %-8s%n",
                    s.getName(), s.getAverage(), s.getHighest(), s.getLowest(), s.getLetterGrade());

            if (topStudent == null || s.getAverage() > topStudent.getAverage()) topStudent = s;
            if (lowStudent == null || s.getAverage() < lowStudent.getAverage()) lowStudent = s;
        }
        System.out.println("----------------------------------------------------------");
        ArrayList<Double> allGrades = collectAllGrades();
        if (!allGrades.isEmpty()) {
            double sum = 0;
            for (double g : allGrades) sum += g;
            System.out.printf("Class average (all grades): %.2f%n", sum / allGrades.size());
        }
        if (topStudent != null) {
            System.out.printf("Top performing student: %s (avg %.2f)%n", topStudent.getName(), topStudent.getAverage());
        }
        if (lowStudent != null) {
            System.out.printf("Lowest performing student: %s (avg %.2f)%n", lowStudent.getName(), lowStudent.getAverage());
        }
        System.out.println("==========================================================\n");
    }
    private ArrayList<Double> collectAllGrades() {
        ArrayList<Double> all = new ArrayList<>();
        for (Student s : students) {
            all.addAll(s.getGrades());
        }
        return all;
    }
}
