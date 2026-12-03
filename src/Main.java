/**************************************
 * Course Tracker Program
 * Ahmad Zaidan
 * ************************************/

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

        //assuming that grades range [0,100]
        while (grade < 0 || grade > 100) {
            System.out.println("Invalid grade score.");
            System.out.print("Please enter the grade score: ");
            grade = scnr.nextDouble();
        }
    }

    public void setCreditHours(Scanner scnr) {
        System.out.print("Please enter the credit hours: ");
        creditHours = scnr.nextInt();

        //assuming that courses have [1,4] credit hours
        while (creditHours < 1 || creditHours > 4) {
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
        totalCreditHours = 0;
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
            if (grade < 60) {  //F
                totalPoints += 0;
            } else if (grade < 70) {  //D
                totalPoints += courses.get(i).getCreditHours();
            } else if (grade < 80) {  //C
                totalPoints += 2 * courses.get(i).getCreditHours();
            } else if (grade < 90) {  //B
                totalPoints += 3 * courses.get(i).getCreditHours();
            } else {  //A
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

        //stores courses for user to store data into
        ArrayList<Course> courses = new ArrayList<>();

        int numCourses;
        System.out.print("How many courses have you taken? ");
        numCourses = scnr.nextInt();
        System.out.println();

        //building array list from user input
        for (int i = 0; i < numCourses; i++) {
            Course newCourse = new Course();
            newCourse.setName(scnr);
            newCourse.setGrade(scnr);
            newCourse.setCreditHours(scnr);
            courses.add(newCourse);
            System.out.println();
        }

        //GPA object made to set up calculations
        GPA gpa = new GPA();
        gpa.setTotalCreditHours(courses);
        gpa.setTotalPoints(courses);
        gpa.calculateGPA();

        //file handling
        try {
            FileWriter outputFile = new FileWriter("gpa.txt");

            outputFile.write("Your courses:\n");

            //courses and information are output into a file with formatting
            for (int i = 0; i < numCourses; i++) {
                String buildString = "    " + courses.get(i).getName() + ", "
                                            + courses.get(i).getCreditHours() + ": "
                                            + courses.get(i).getGrade() + "\n";
                outputFile.write(buildString);
            }

            //GPA is displayed at the end
            String gradePointAverage = String.format("%.2f", gpa.getGPA());
            outputFile.write("Your GPA: " + gradePointAverage);
            outputFile.close();
        }
        catch (IOException e) {
            System.out.println("File couldn't be opened");
        }

    }
}