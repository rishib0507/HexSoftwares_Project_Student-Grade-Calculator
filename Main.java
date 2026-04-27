import java.util.Scanner;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        StudentRecord[] studentList = new StudentRecord[100];
        int totalStudents = 0;
        while (true) {
            System.out.println("\n==================================================");
            System.out.println("              STUDENT GRADE CALCULATOR            ");
            System.out.println("==================================================");
            System.out.println("1. Add Student Record");
            System.out.println("2. View All Student Reports");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Display Class Summary");
            System.out.println("6. Display Rank List");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = readIntInRange(1, 7);
            switch (choice) {
                case 1:
                    if (totalStudents >= studentList.length) {
                        System.out.println("\nStorage is full. You cannot add more students.");
                        break;
                    }
                    System.out.print("How many students do you want to add? ");
                    int countToAdd = readPositiveInt();
                    if (totalStudents + countToAdd > studentList.length) {
                        countToAdd = studentList.length - totalStudents;
                        System.out.println("Only " + countToAdd + " student(s) can be added now.");
                    }
                    for (int i = 0; i < countToAdd; i++) {
                        System.out.println("\nEntering details for student " + (totalStudents + 1));
                        studentList[totalStudents] = createStudent();
                        totalStudents++;
                    }
                    System.out.println("\nStudent record(s) saved successfully.");
                    break;
                case 2:
                    if (totalStudents == 0) {
                        System.out.println("\nNo student records available.");
                    } else {
                        for (int i = 0; i < totalStudents; i++) {
                            studentList[i].displayReportCard();
                        }
                    }
                    break;
                case 3:
                    if (totalStudents == 0) {
                        System.out.println("\nNo student records available.");
                    } else {
                        searchStudent(studentList, totalStudents);
                    }
                    break;
                case 4:
                    if (totalStudents == 0) {
                        System.out.println("\nNo student records available.");
                    } else {
                        updateStudentMarks(studentList, totalStudents);
                    }
                    break;
                case 5:
                    if (totalStudents == 0) {
                        System.out.println("\nNo student records available.");
                    } else {
                        displayClassSummary(studentList, totalStudents);
                    }
                    break;
                case 6:
                    if (totalStudents == 0) {
                        System.out.println("\nNo student records available.");
                    } else {
                        displayRankList(studentList, totalStudents);
                    }
                    break;

                case 7:
                    System.out.println("\nThank you for using the Student Grade Calculator.");
                    return;
            }
        }
    }
    public static StudentRecord createStudent() {
        System.out.println("\n---------------- Enter Student Details ----------------");
        System.out.print("Student Name: ");
        String studentName = readNonEmptyString();
        System.out.print("Roll Number: ");
        String rollNumber = readNonEmptyString();
        System.out.print("Branch: ");
        String branch = readNonEmptyString();
        System.out.print("Semester: ");
        String semester = readNonEmptyString();
        System.out.print("Section: ");
        String section = readNonEmptyString();
        System.out.print("Attendance Percentage: ");
        double attendance = readDoubleInRange(0, 100);
        System.out.print("Number of Subjects: ");
        int subjectCount = readPositiveInt();
        String[] subjectNames = new String[subjectCount];
        double[] subjectMarks = new double[subjectCount];
        System.out.println("\n---------------- Enter Subject Details ----------------");
        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Subject " + (i + 1) + " Name: ");
            subjectNames[i] = readNonEmptyString();
            System.out.print("Marks in " + subjectNames[i] + " (0-100): ");
            subjectMarks[i] = readDoubleInRange(0, 100);
        }
        return new StudentRecord(studentName, rollNumber, branch, semester, section, attendance, subjectNames, subjectMarks);
    }
    public static void searchStudent(StudentRecord[] studentList, int totalStudents) {
        System.out.print("\nEnter Roll Number to search: ");
        String rollToSearch = readNonEmptyString();
        for (int i = 0; i < totalStudents; i++) {
            if (studentList[i].getRollNumber().equalsIgnoreCase(rollToSearch)) {
                System.out.println("\nStudent found successfully.");
                studentList[i].displayReportCard();
                return;
            }
        }
        System.out.println("No student found with this roll number.");
    }
    public static void updateStudentMarks(StudentRecord[] studentList, int totalStudents) {
        System.out.print("\nEnter Roll Number to update marks: ");
        String rollToSearch = readNonEmptyString();
        for (int i = 0; i < totalStudents; i++) {
            if (studentList[i].getRollNumber().equalsIgnoreCase(rollToSearch)) {
                System.out.println("\nStudent found: " + studentList[i].getName());
                studentList[i].updateMarks();
                System.out.println("Marks updated successfully.");
                return;
            }
        }
        System.out.println("No student found with this roll number.");
    }
    public static void displayClassSummary(StudentRecord[] studentList, int totalStudents) {
        double totalPercentage = 0;
        int passedStudents = 0;
        int failedStudents = 0;
        StudentRecord topper = studentList[0];
        StudentRecord lowestScorer = studentList[0];
        for (int i = 0; i < totalStudents; i++) {
            double currentPercentage = studentList[i].calculatePercentage();
            totalPercentage += currentPercentage;
            if (studentList[i].getResult().equals("PASS")) {
                passedStudents++;
            } else {
                failedStudents++;
            }
            if (currentPercentage > topper.calculatePercentage()) {
                topper = studentList[i];
            }
            if (currentPercentage < lowestScorer.calculatePercentage()) {
                lowestScorer = studentList[i];
            }
        }
        double classAverage = totalPercentage / totalStudents;
        System.out.println("\n==================================================");
        System.out.println("                  CLASS SUMMARY                   ");
        System.out.println("==================================================");
        System.out.println("Total Students        : " + totalStudents);
        System.out.println("Passed Students       : " + passedStudents);
        System.out.println("Failed Students       : " + failedStudents);
        System.out.println("Class Average         : " + String.format("%.2f", classAverage) + "%");
        System.out.println("Topper                : " + topper.getName() + " (" + topper.getRollNumber() + ")");
        System.out.println("Topper Percentage     : " + String.format("%.2f", topper.calculatePercentage()) + "%");
        System.out.println("Lowest Performer      : " + lowestScorer.getName() + " (" + lowestScorer.getRollNumber() + ")");
        System.out.println("Lowest Percentage     : " + String.format("%.2f", lowestScorer.calculatePercentage()) + "%");
        System.out.println("==================================================");
    }
    public static void displayRankList(StudentRecord[] studentList, int totalStudents) {
        StudentRecord[] rankedStudents = new StudentRecord[totalStudents];
        for (int i = 0; i < totalStudents; i++) {
            rankedStudents[i] = studentList[i];
        }
        for (int i = 0; i < totalStudents - 1; i++) {
            for (int j = 0; j < totalStudents - i - 1; j++) {
                if (rankedStudents[j].calculatePercentage() < rankedStudents[j + 1].calculatePercentage()) {
                    StudentRecord temp = rankedStudents[j];
                    rankedStudents[j] = rankedStudents[j + 1];
                    rankedStudents[j + 1] = temp;
                }
            }
        }
        System.out.println("\n==================================================");
        System.out.println("                    RANK LIST                     ");
        System.out.println("==================================================");
        System.out.printf("%-6s %-20s %-15s %-12s%n", "Rank", "Name", "Roll No", "Percentage");
        System.out.println("--------------------------------------------------");

        for (int i = 0; i < totalStudents; i++) {
            System.out.printf("%-6d %-20s %-15s %-12.2f%n",
                    i + 1,
                    rankedStudents[i].getName(),
                    rankedStudents[i].getRollNumber(),
                    rankedStudents[i].calculatePercentage());
        }

        System.out.println("==================================================");
    }
    public static int readPositiveInt() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.print("Please enter a number greater than 0: ");
            } catch (Exception e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }
    public static int readIntInRange(int min, int max) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Enter a number between " + min + " and " + max + ": ");
            } catch (Exception e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }
    public static double readDoubleInRange(double min, double max) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Enter a value between " + min + " and " + max + ": ");
            } catch (Exception e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    public static String readNonEmptyString() {
        while (true) {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.print("This field cannot be empty. Please enter again: ");
        }
    }
}
class StudentRecord {
    private String name;
    private String rollNumber;
    private String branch;
    private String semester;
    private String section;
    private double attendance;
    private String[] subjects;
    private double[] marks;
    public StudentRecord(String name, String rollNumber, String branch, String semester, String section,
                         double attendance, String[] subjects, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.semester = semester;
        this.section = section;
        this.attendance = attendance;
        this.subjects = subjects;
        this.marks = marks;
    }
    public String getName() {
        return name;
    }
    public String getRollNumber() {
        return rollNumber;
    }
    public double calculateTotal() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }
    public double calculateAverage() {
        return calculateTotal() / marks.length;
    }
    public double calculatePercentage() {
        return (calculateTotal() / (marks.length * 100.0)) * 100.0;
    }
    public boolean hasFailedSubject() {
        for (double mark : marks) {
            if (mark < 40) {
                return true;
            }
        }
        return false;
    }
    public String getGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B+";
        else if (percentage >= 60) return "B";
        else if (percentage >= 50) return "C";
        else if (percentage >= 40) return "D";
        else return "F";
    }
    public String getResult() {
        return hasFailedSubject() ? "FAIL" : "PASS";
    }
    public String getRemark() {
        double percentage = calculatePercentage();
        if (hasFailedSubject()) {
            return "The student needs improvement in one or more subjects.";
        } else if (percentage >= 85 && attendance >= 85) {
            return "Excellent academic performance with strong attendance.";
        } else if (percentage >= 70) {
            return "Very good overall performance.";
        } else if (percentage >= 50) {
            return "Good effort. Keep working consistently.";
        } else {
            return "Average performance. More focus is needed.";
        }
    }
    public int getHighestSubjectIndex() {
        int bestIndex = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[bestIndex]) {
                bestIndex = i;
            }
        }
        return bestIndex;
    }
    public int getLowestSubjectIndex() {
        int weakIndex = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < marks[weakIndex]) {
                weakIndex = i;
            }
        }
        return weakIndex;
    }
    public void updateMarks() {
        System.out.println("\nCurrent subjects and marks:");
        for (int i = 0; i < subjects.length; i++) {
            System.out.println((i + 1) + ". " + subjects[i] + " - " + marks[i]);
        }
        System.out.print("Enter subject number to update: ");
        int subjectChoice = Main.readIntInRange(1, subjects.length);
        System.out.print("Enter new marks for " + subjects[subjectChoice - 1] + ": ");
        double newMarks = Main.readDoubleInRange(0, 100);
        marks[subjectChoice - 1] = newMarks;
    }
    public void displayReportCard() {
        int bestSubjectIndex = getHighestSubjectIndex();
        int weakestSubjectIndex = getLowestSubjectIndex();
        System.out.println("\n==================================================");
        System.out.println("                 STUDENT REPORT CARD              ");
        System.out.println("==================================================");
        System.out.println("Name                 : " + name);
        System.out.println("Roll Number          : " + rollNumber);
        System.out.println("Branch               : " + branch);
        System.out.println("Semester             : " + semester);
        System.out.println("Section              : " + section);
        System.out.println("Attendance           : " + String.format("%.2f", attendance) + "%");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-5s %-22s %-10s%n", "No.", "Subject", "Marks");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("%-5d %-22s %-10.2f%n", (i + 1), subjects[i], marks[i]);
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Total Marks          : " + String.format("%.2f", calculateTotal()));
        System.out.println("Average Marks        : " + String.format("%.2f", calculateAverage()));
        System.out.println("Percentage           : " + String.format("%.2f", calculatePercentage()) + "%");
        System.out.println("Grade                : " + getGrade());
        System.out.println("Result               : " + getResult());
        System.out.println("Best Subject         : " + subjects[bestSubjectIndex] + " (" + String.format("%.2f", marks[bestSubjectIndex]) + ")");
        System.out.println("Weakest Subject      : " + subjects[weakestSubjectIndex] + " (" + String.format("%.2f", marks[weakestSubjectIndex]) + ")");
        System.out.println("Distinction          : " + (calculatePercentage() >= 75 ? "Yes" : "No"));
        System.out.println("Remark               : " + getRemark());
        System.out.println("==================================================");
    }
}