import java.util.*;

// ============================================================
//  Subject Class — stores subject name and marks
// ============================================================
class Subject {
    private String subjectName;
    private double marks;
    private static final double MAX_MARKS = 100.0;

    public Subject(String subjectName, double marks) {
        if (marks < 0 || marks > MAX_MARKS) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and " + MAX_MARKS);
        }
        this.subjectName = subjectName;
        this.marks       = marks;
    }

    // Getters
    public String getSubjectName() { return subjectName; }
    public double getMarks()       { return marks; }
    public static double getMaxMarks() { return MAX_MARKS; }

    // Setters
    public void setSubjectName(String name) { this.subjectName = name; }
    public void setMarks(double marks) {
        if (marks < 0 || marks > MAX_MARKS)
            throw new IllegalArgumentException("Marks out of valid range.");
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("  %-25s %6.1f / %.0f", subjectName, marks, MAX_MARKS);
    }
}

// ============================================================
//  GradeCalculator Class — calculates average and letter grade
// ============================================================
class GradeCalculator {

    /** Returns total of all subject marks */
    public static double calculateTotal(List<Subject> subjects) {
        double total = 0;
        for (Subject s : subjects) total += s.getMarks();
        return total;
    }

    /** Returns average percentage */
    public static double calculateAverage(List<Subject> subjects) {
        if (subjects.isEmpty()) return 0.0;
        return calculateTotal(subjects) / subjects.size();
    }

    /** Assigns letter grade based on average percentage */
    public static String getLetterGrade(double average) {
        if (average >= 80) return "A+";
        if (average >= 70) return "A";
        if (average >= 60) return "B";
        if (average >= 50) return "C";
        if (average >= 40) return "D";
        return "F";
    }

    /** Returns GPA on a 4.0 scale */
    public static double getGPA(double average) {
        if (average >= 80) return 4.00;
        if (average >= 70) return 3.50;
        if (average >= 60) return 3.00;
        if (average >= 50) return 2.00;
        if (average >= 40) return 1.00;
        return 0.00;
    }

    /** Returns pass/fail status */
    public static String getStatus(double average) {
        return average >= 40 ? "PASS" : "FAIL";
    }

    /** Returns remarks based on grade */
    public static String getRemarks(String grade) {
        switch (grade) {
            case "A+": return "Outstanding";
            case "A":  return "Excellent";
            case "B":  return "Very Good";
            case "C":  return "Good";
            case "D":  return "Satisfactory";
            default:   return "Needs Improvement";
        }
    }
}

// ============================================================
//  Student Class — stores student name, ID, and subjects
//  Demonstrates Encapsulation
// ============================================================
class Student {
    private String studentId;
    private String studentName;
    private List<Subject> subjects;

    public Student(String studentId, String studentName) {
        this.studentId   = studentId;
        this.studentName = studentName;
        this.subjects    = new ArrayList<>();
    }

    // Getters
    public String getStudentId()     { return studentId; }
    public String getStudentName()   { return studentName; }
    public List<Subject> getSubjects() { return subjects; }

    // Setters
    public void setStudentName(String name) { this.studentName = name; }

    /** Adds a subject (prevents duplicates) */
    public boolean addSubject(Subject subject) {
        for (Subject s : subjects) {
            if (s.getSubjectName().equalsIgnoreCase(subject.getSubjectName())) {
                System.out.println("  Subject '" + subject.getSubjectName()
                        + "' already exists for this student.");
                return false;
            }
        }
        subjects.add(subject);
        return true;
    }

    /** Returns number of subjects enrolled */
    public int getSubjectCount() { return subjects.size(); }

    @Override
    public String toString() {
        return "ID: " + studentId + " | Name: " + studentName
             + " | Subjects: " + subjects.size();
    }
}

// ============================================================
//  ResultCard Class — extends Student (Inheritance)
//  Responsible for displaying the formatted result summary
// ============================================================
class ResultCard extends Student {

    public ResultCard(Student student) {
        super(student.getStudentId(), student.getStudentName());
        // Copy all subjects from the original student
        for (Subject s : student.getSubjects()) {
            super.addSubject(s);
        }
    }

    /** Prints a fully formatted result card to the console */
    public void displayResultCard() {
        List<Subject> subjects = getSubjects();

        if (subjects.isEmpty()) {
            System.out.println("  No subjects added yet for " + getStudentName());
            return;
        }

        double total   = GradeCalculator.calculateTotal(subjects);
        double average = GradeCalculator.calculateAverage(subjects);
        String grade   = GradeCalculator.getLetterGrade(average);
        double gpa     = GradeCalculator.getGPA(average);
        String status  = GradeCalculator.getStatus(average);
        String remarks = GradeCalculator.getRemarks(grade);

        double maxTotal = subjects.size() * Subject.getMaxMarks();

        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════╗");
        System.out.println("  ║         STUDENT RESULT CARD              ║");
        System.out.println("  ║       Premier University, CSE Dept.      ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf( "  ║  Student Name : %-25s ║%n", getStudentName());
        System.out.printf( "  ║  Student ID   : %-25s ║%n", getStudentId());
        System.out.printf( "  ║  Total Subjects: %-24d ║%n", subjects.size());
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf( "  ║  %-25s  %8s  ║%n", "SUBJECT", "MARKS");
        System.out.println("  ╠══════════════════════════════════════════╣");
        for (Subject s : subjects) {
            System.out.printf("  ║  %-25s  %5.1f/100 ║%n",
                    s.getSubjectName(), s.getMarks());
        }
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf( "  ║  Total Marks  : %6.1f / %6.1f          ║%n", total, maxTotal);
        System.out.printf( "  ║  Average      : %6.2f%%                  ║%n", average);
        System.out.printf( "  ║  Letter Grade : %-25s ║%n", grade);
        System.out.printf( "  ║  GPA (4.0)    : %-25s ║%n", String.format("%.2f", gpa));
        System.out.printf( "  ║  Status       : %-25s ║%n", status);
        System.out.printf( "  ║  Remarks      : %-25s ║%n", remarks);
        System.out.println("  ╚══════════════════════════════════════════╝");
        System.out.println();
    }

    /** Prints a compact single-line summary */
    public void displaySummary() {
        List<Subject> subjects = getSubjects();
        if (subjects.isEmpty()) {
            System.out.printf("  %-6s  %-20s  %5s  %6s  %6s  %7s%n",
                    getStudentId(), getStudentName(), "N/A", "N/A", "N/A", "N/A");
            return;
        }
        double avg   = GradeCalculator.calculateAverage(subjects);
        String grade = GradeCalculator.getLetterGrade(avg);
        String status = GradeCalculator.getStatus(avg);
        System.out.printf("  %-6s  %-20s  %5d  %6.2f  %6s  %7s%n",
                getStudentId(), getStudentName(),
                subjects.size(), avg, grade, status);
    }
}

// ============================================================
//  Main Class — console menu interface
// ============================================================
public class StudentGradeSystem {

    private static final List<Student> studentList = new ArrayList<>();
    private static final Scanner       scanner     = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║    Student Grade Management System       ║");
        System.out.println("║       Premier University — CSE           ║");
        System.out.println("║  LOOP INFINITY -FAHIM,ONIK,TAREK,SAKIB   ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1:  addStudent();          break;
                case 2:  addSubjectToStudent(); break;
                case 3:  viewResultCard();      break;
                case 4:  viewAllStudents();     break;
                case 5:  viewAllResults();      break;
                case 6:  running = false;
                         System.out.println("\n  Goodbye!\n"); break;
                default: System.out.println("  Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    // ── Menu ────────────────────────────────────────────────
    private static void printMainMenu() {
        System.out.println("\n  ┌─────────────────────────────┐");
        System.out.println("  │         MAIN MENU           │");
        System.out.println("  ├─────────────────────────────┤");
        System.out.println("  │  1. Add Student             │");
        System.out.println("  │  2. Add Subject & Marks     │");
        System.out.println("  │  3. View Result Card        │");
        System.out.println("  │  4. List All Students       │");
        System.out.println("  │  5. View All Results        │");
        System.out.println("  │  6. Exit                    │");
        System.out.println("  └─────────────────────────────┘");
    }

    // ── Option 1: Add Student ───────────────────────────────
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("  Student ID   : ");
        String id = scanner.nextLine().trim();

        // Check duplicate ID
        for (Student s : studentList) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                System.out.println("  Student ID already exists.");
                return;
            }
        }

        System.out.print("  Student Name : ");
        String name = scanner.nextLine().trim();

        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("  ID and Name cannot be empty.");
            return;
        }

        studentList.add(new Student(id, name));
        System.out.println("  Student '" + name + "' added successfully.");
    }

    // ── Option 2: Add Subject & Marks ──────────────────────
    private static void addSubjectToStudent() {
        System.out.println("\n--- Add Subject & Marks ---");
        if (studentList.isEmpty()) {
            System.out.println("  No students registered yet.");
            return;
        }

        System.out.print("  Enter Student ID: ");
        String id = scanner.nextLine().trim();
        Student found = findStudentById(id);

        if (found == null) {
            System.out.println("  Student not found.");
            return;
        }

        System.out.print("  Subject Name  : ");
        String subName = scanner.nextLine().trim();
        if (subName.isEmpty()) { System.out.println("  Subject name cannot be empty."); return; }

        double marks = readDouble("  Marks (0-100): ");
        try {
            Subject subject = new Subject(subName, marks);
            if (found.addSubject(subject)) {
                System.out.println("  Subject '" + subName + "' added with marks " + marks);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("  Error: " + e.getMessage());
        }
    }

    // ── Option 3: View Result Card ──────────────────────────
    private static void viewResultCard() {
        System.out.println("\n--- View Result Card ---");
        if (studentList.isEmpty()) { System.out.println("  No students registered."); return; }

        System.out.print("  Enter Student ID: ");
        String id = scanner.nextLine().trim();
        Student found = findStudentById(id);

        if (found == null) { System.out.println("  Student not found."); return; }

        ResultCard card = new ResultCard(found);
        card.displayResultCard();
    }

    // ── Option 4: List All Students ────────────────────────
    private static void viewAllStudents() {
        System.out.println("\n--- All Registered Students ---");
        if (studentList.isEmpty()) { System.out.println("  No students yet."); return; }
        studentList.forEach(s -> System.out.println("  " + s));
    }

    // ── Option 5: All Results Summary ──────────────────────
    private static void viewAllResults() {
        System.out.println("\n--- All Student Results ---");
        if (studentList.isEmpty()) { System.out.println("  No students yet."); return; }
        System.out.printf("  %-6s  %-20s  %5s  %6s  %6s  %7s%n",
                "ID", "Name", "Subjs", "Avg %", "Grade", "Status");
        System.out.println("  " + "─".repeat(58));
        for (Student s : studentList) {
            ResultCard card = new ResultCard(s);
            card.displaySummary();
        }
    }

    // ── Helpers ─────────────────────────────────────────────
    private static Student findStudentById(String id) {
        for (Student s : studentList)
            if (s.getStudentId().equalsIgnoreCase(id)) return s;
        return null;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try { int v = Integer.parseInt(scanner.nextLine().trim()); return v; }
        catch (NumberFormatException e) { return -1; }
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        try { return Double.parseDouble(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }
}
