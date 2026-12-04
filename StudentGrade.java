import java.util.Scanner;
 
public class StudentGrade {
 
   
    public static void studInfo(String studNum, String studName, String course, String yearLevel) {
        String formattedYear = yearLevel;
        if (yearLevel.equalsIgnoreCase("1st year")) {
            formattedYear = "First Year";
        } else if (yearLevel.equalsIgnoreCase("2nd year")) {
            formattedYear = "Second Year";
        } else if (yearLevel.equalsIgnoreCase("3rd year")) {
            formattedYear = "Third Year";
        } else if (yearLevel.equalsIgnoreCase("4th year")) {
            formattedYear = "Fourth Year";
        }
 
        System.out.println("Student Details: " + studNum + " " + course + " " + formattedYear);
        System.out.println("Full Name:" + studName);
    }
 

    public static String getEquiv(double average, char choice) {
        String equiv = "";
 
        switch (Character.toUpperCase(choice)) {
            case 'L':
                if (average >= 90 && average <= 100) {
                    equiv = "A";
                } else if (average >= 83 && average < 90) {
                    equiv = "B";
                } else if (average >= 75 && average < 83) {
                    equiv = "C";
                } else if (average >= 60 && average < 75) {
                    equiv = "D";
                } else if (average < 60 && average >= 0) {
                    equiv = "F";
                } else {
                    equiv = "Invalid Grade";
                }
                break;
 
            case 'N':
                if (average >= 96 && average <= 100) {
                    equiv = "4.00";
                } else if (average >= 90 && average < 96) {
                    equiv = "3.50";
                } else if (average >= 84 && average < 90) {
                    equiv = "3.00";
                } else if (average >= 77 && average < 84) {
                    equiv = "2.50";
                } else if (average >= 70 && average < 77) {
                    equiv = "2.00";
                } else if (average < 70 && average >= 0) {
                    equiv = "1.00";
                } else {
                    equiv = "Invalid Grade";
                }
                break;
 
            default:
                equiv = "Invalid Choice";
                break;
        }
 
        return equiv;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = "--------------------------------------------------------------";
 
        System.out.println(line);
        System.out.print("Student Number       :");
        String studNum = sc.nextLine();
 
        System.out.print("Student Name         :");
        String studName = sc.nextLine();
 
        System.out.print("Course               :");
        String course = sc.nextLine();
 
        System.out.print("Year Level           :");
        String yearLevel = sc.nextLine();
 
        System.out.println(line);
        System.out.println("Enter Grades:");
        System.out.print("Grade 1              : ");
        double g1 = sc.nextDouble();
 
        System.out.print("Grade 2              : ");
        double g2 = sc.nextDouble();
 
        System.out.print("Grade 3              : ");
        double g3 = sc.nextDouble();
 
        System.out.println(line);
        System.out.print("Display Letter Grade or Numeric Grade[L|N]?");
        char choice = sc.next().charAt(0);
        System.out.println(line);
 
  
        double average = (g1 + g2 + g3) / 3.0;
        String remarks = (average >= 75) ? "Passed" : "Failed";
 
  
        studInfo(studNum, studName, course, yearLevel);
        System.out.println(line);
 
        
        String equivalent = getEquiv(average, choice);
        String gradeLabel = (Character.toUpperCase(choice) == 'N') ? "Numeric Grade is" : "Letter Grade is";
 
        System.out.printf("Average is           : %.2f%n", average);
        System.out.printf("%-21s: %s%n", gradeLabel, equivalent);
        System.out.println("Remarks              : " + remarks);
        System.out.println(line);
 
        sc.close();
    }
}