import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;

class Course {
    private String name;
    private double grade;
    private int creditHours;

    public Course() {  //constructor
        name = "";
        grade = 0;
        creditHours = 0;
    }

    public void setName(Scanner scnr) {
        scnr.nextLine();  //clear buffer
        System.out.print("Please enter the course name: ");
        name = scnr.nextLine();

        while (name.length() < 2) {
            System.out.println("Invalid course name.");
            System.out.print("Please enter the course name: ");
            name = scnr.nextLine();
        }
    }

    public void setGrade(Scanner scnr) {
        System.out.print("Please enter the grade score: ");
        grade = scnr.nextDouble();

        while (grade < 0 || grade > 100) {
            System.out.println("Invalid grade score.");
            System.out.print("Please enter the grade score: ");
            grade = scnr.nextDouble();
        }
    }

    public void setCreditHours(Scanner scnr) {
        System.out.print("Please enter the credit hours: ");
        creditHours = scnr.nextInt();

        while (creditHours < 0 || creditHours > 4) {
            System.out.println("Invalid credit hours.");
            System.out.print("Please enter the credit hours: ");
            creditHours = scnr.nextInt();
        }
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    public int getCreditHours() {
        return creditHours;
    }
}

class GPA {
    private int totalCreditHours;
    private double totalPoints;
    private double gpa;

    public GPA() {  //constructor
        totalCreditHours = 1;  //to avoid divide by zero
        totalPoints = 0;
        gpa = 0;
    }

    public void setTotalCreditHours(ArrayList<Course> courses) {
        for (int i = 0; i < courses.size(); i++) {
            totalCreditHours += courses.get(i).getCreditHours();
        }
    }

    public void setTotalPoints(ArrayList<Course> courses) {
        double grade;
        for (int i = 0; i < courses.size(); i++) {
            grade = courses.get(i).getGrade();
            if (grade < 60) {
                totalPoints += 0;
            } else if (grade < 70) {
                totalPoints += courses.get(i).getCreditHours();
            } else if (grade < 80) {
                totalPoints += 2 * courses.get(i).getCreditHours();
            } else if (grade < 90) {
                totalPoints += 3 * courses.get(i).getCreditHours();
            } else {
                totalPoints += 4 * courses.get(i).getCreditHours();
            }
        }
    }

    public void calculateGPA() {
        gpa = totalPoints / totalCreditHours;
    }

    public double getGPA() {
        return gpa;
    }
}

public class Main
{
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        ArrayList<Course> courses = new ArrayList<>();

        int numCourses;
        System.out.print("How many courses have you taken? ");
        numCourses = scnr.nextInt();
        System.out.println();

        for (int i = 0; i < numCourses; i++) {
            Course newCourse = new Course();
            newCourse.setName(scnr);
            newCourse.setGrade(scnr);
            newCourse.setCreditHours(scnr);
            courses.add(newCourse);
            System.out.println();
        }

        GPA gpa = new GPA();
        //GPA gpa = new GPA();
        gpa.setTotalCreditHours(courses);
        gpa.setTotalPoints(courses);
        gpa.calculateGPA();

        try {
            FileWriter outputFile = new FileWriter("gpa.txt");

            outputFile.write("Your courses:\n");

            for (int i = 0; i < numCourses; i++) {
                String buildString = "    " + courses.get(i).getName() + ", "
                                            + courses.get(i).getCreditHours() + ": "
                                            + courses.get(i).getGrade() + "\n";
                outputFile.write(buildString);
            }

            String gradePointAverage = String.format("%.2f", gpa.getGPA());
            outputFile.write("Your GPA: " + gradePointAverage);

            outputFile.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}