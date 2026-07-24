import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Java Marks: ");
        int java = sc.nextInt();

        System.out.print("Enter SQL Marks: ");
        int sql = sc.nextInt();

        System.out.print("Enter HTML Marks: ");
        int html = sc.nextInt();

        int total = java + sql + html;
        double average = total / 3.0;

        System.out.println("\n----- RESULT -----");
        System.out.println("Name : " + name);
        System.out.println("Total : " + total);
        System.out.println("Average : " + average);

        if (average >= 90)
            System.out.println("Grade : A");
        else if (average >= 75)
            System.out.println("Grade : B");
        else if (average >= 60)
            System.out.println("Grade : C");
        else
            System.out.println("Grade : Fail");

        sc.close();
    }
}