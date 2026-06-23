import java.util.Scanner;
public class StudentInfo {
     public static void main(String []args) {
    Scanner input=new Scanner(System.in);
//Variables
// & Collecting students records
    System.out.println("Enter Full Name:" );
    String fullname=input.nextLine();
    System.out.println("Enter Index Number:");
         String indexNumber = input.nextLine();
    System.out.println("Enter Age:");
    int age = input.nextInt();
    input.nextLine();
    System.out.println("Enter Gender(M/F):");
    String gender = input.nextLine();
         System.out.println("Enter Department:");
         String department = input.nextLine();
         System.out.println("Enter Level:");
        int level = input.nextInt();
         System.out.println("Enter GPA:");
         double gpa = input.nextDouble();
        String adultStatus=input.nextLine();
        String academicStatus=input.nextLine();
         System.out.println("\nStudent Details");
         System.out.println("Name:" + fullname);
         System.out.println("Age:"+ age);
         System.out.println("Gender:"+ gender);
         System.out.println("Index Number:" + indexNumber);
         System.out.println("Department:"+ department);
         System.out.println("Level:"+ level);
         System.out.println("GPA:"+ gpa);

// Checking Adult Status
         if(age>=18)
         {
             adultStatus="Yes";
         }else{
              adultStatus="No";
         }
         if (gpa>=3.5 && gpa<=4.0)
         {
             academicStatus="First Class";
         }
         else if( gpa>=3.0 && gpa<=3.5)
         {
             academicStatus="Second Class Upper";
         }
         else if(gpa>=2.5 && gpa<=3.0)
         {
             academicStatus="Second Class Lower";
         }
         else {
             academicStatus="Pass";
         }
         System.out.println("Adult Status:"+ adultStatus);
         System.out.println("Academic Status:"+ academicStatus);
     }

}
