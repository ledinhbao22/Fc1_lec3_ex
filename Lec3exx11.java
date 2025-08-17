import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Lec3exx11 {
    public static void main(String[] args) {
        EnterAndDisplayStudentInfo();
    }

    public static void EnterAndDisplayStudentInfo() {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try {
            System.out.print("Enter student id: ");
            String id = sc.nextLine();

            System.out.print("Enter full name: ");
            String fullName = sc.nextLine();

            System.out.print("Enter birthday (dd/MM/yyyy): ");
            String birthStr = sc.nextLine();
            Date birthday = sdf.parse(birthStr);

            System.out.print("Enter major: ");
            String major = sc.nextLine();

            System.out.print("Enter GPA: ");
            float gpa = Float.parseFloat(sc.nextLine());

            DisplayStudentInfo(id, fullName, birthday, major, gpa);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void DisplayStudentInfo(String id, String fullName, Date birthday, String major, float gpa) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("\n===== Student Information =====");
        System.out.println("ID: " + id);
        System.out.println("Full Name: " + fullName);
        System.out.println("Birthday: " + sdf.format(birthday));
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
    }
}
