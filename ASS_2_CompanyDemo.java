import java.util.Scanner;

 class Company {

     int companyId;
     int employeeCount;

     // static variable is shared by all Company objects
     static String companyName;

     // static block runs only once when the class is loaded
     static {
         companyName = "SYANTREX TECHNOLOGIES";
         System.out.println("Company information initialized.");
     }

     // Constructor is used to initialize object details
     Company(int companyId, int employeeCount) {
         this.companyId = companyId;
         this.employeeCount = employeeCount;
     }

     // This method displays company details
     void displayDetails() {
         System.out.println("Company ID: " + companyId);
         System.out.println("Company Name: " + companyName);
         System.out.println("Employee Count: " + employeeCount);
         System.out.println();
     }
 }

 public class ASS_2_CompanyDemo {
     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         // Take details of first company
         System.out.print("Enter Company 1 ID: ");
         int id1 = sc.nextInt();

         System.out.print("Enter Company 1 Employee Count: ");
         int count1 = sc.nextInt();

         // Create first Company object
         Company c1 = new Company(id1, count1);

         // Take details of second company
         System.out.print("\nEnter Company 2 ID: ");
         int id2 = sc.nextInt();

         System.out.print("Enter Company 2 Employee Count: ");
         int count2 = sc.nextInt();

         // Create second Company object
         Company c2 = new Company(id2, count2);

         System.out.println("\nCompany 1 Details:");

         // Display first object's details
         c1.displayDetails();

         System.out.println("Company 2 Details:");

         // Display second object's details
         c2.displayDetails();

         sc.close();
     }
 }
