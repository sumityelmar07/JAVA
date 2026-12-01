import java.util.Scanner;

 class Employee
 {
     int employeeId;
     String employeeName;
     String department;
     static String companyName;   // shared by all Employee objects

     // static block: runs ONE TIME ONLY, when class is loaded
     // this happens even before the first object is created
     static
     {
         companyName = "Global Infotech Pvt Ltd";
         System.out.println("Static block executed: Company name initialized.");
     }

     // instance initializer block: runs EVERY TIME a new object is created
     // it runs AFTER the static block, but BEFORE the constructor body
     {
         System.out.println("Instance initializer block: New employee object being created...");
     }

     Employee(int employeeId, String employeeName, String department)
     {
         // by the time we reach here, the instance block above has already run
         this.employeeId = employeeId;
         this.employeeName = employeeName;
         this.department = department;
         System.out.println("Constructor executed for employee: " + employeeName);
     }

     void display()
     {
         System.out.println("\n----- Employee Details -----");
         System.out.println("Employee ID   : " + employeeId);
         System.out.println("Employee Name : " + employeeName);
         System.out.println("Department    : " + department);
         System.out.println("Company Name : " + companyName); // same for every employee
     }
 }

 public class ASS_2_EmployeeInitialization
 {
     public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);
         Employee[] employees = new Employee[3];   // array to hold 3 employee objects

         System.out.println(" Enter Employee Details \n");

         for (int i = 0; i < 3; i++)
         {
             System.out.println("Employee " + (i + 1) + ":");
             System.out.print("Employee ID: ");
             int id = sc.nextInt();
             sc.nextLine();
             System.out.print("Employee Name: ");
             String name = sc.nextLine();
             System.out.print("Department: ");
             String dept = sc.nextLine();

             // every time "new Employee(...)" runs below, the instance block
             // and constructor both run again, but the static block does NOT
             employees[i] = new Employee(id, name, dept);
             System.out.println();
         }

         System.out.println(" Displaying All Employee Details ");
         for (int i = 0; i < 3; i++)
         {
             employees[i].display();
         }

         sc.close();





     }
 }
