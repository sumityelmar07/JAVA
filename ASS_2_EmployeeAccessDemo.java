import java.util.Scanner;
public class ASS_2_EmployeeAccessDemo
 {
     public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);

         System.out.print("Enter ASS_2_Employee ID: ");
         int id = sc.nextInt();
         sc.nextLine();
         System.out.print("Enter Department: ");
         String dept = sc.nextLine();
         System.out.print("Enter Salary: ");
         double salary = sc.nextDouble();
         sc.nextLine();
         System.out.print("Enter Designation: ");
         String designation = sc.nextLine();

         ASS_2_Employee emp = new ASS_2_Employee(id, dept, salary, designation);

         System.out.println("\n----- Directly Accessible Members -----");

         // designation is public, so it's the ONLY field we can touch directly here
         System.out.println("Designation (public): " + emp.designation);

         // employeeId is private -> not visible outside its own class at all
         // System.out.println(emp.employeeId); // would give compile error

         // department has default access -> only visible inside the "organization" package
         // this class is outside that package, so it cannot see it directly
         // System.out.println(emp.department); // would give compile error

         // salary is protected -> visible to subclasses, but this class is NOT
         // a subclass of ASS_2_Employee, so direct access is blocked here too
         // System.out.println(emp.salary); // would give compile error

         System.out.println("\n----- Accessed via Public Methods -----");
         // since direct access is blocked, we go through the "safe door" methods instead
         System.out.println("ASS_2_Employee ID (via method): " + emp.getEmployeeId());
         System.out.println("Department (via method): " + emp.getDepartment());
         System.out.println("Salary (via method): " + emp.getSalary());

         sc.close();
     }
 }
