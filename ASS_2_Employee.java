public class ASS_2_Employee
 {
     // testing all four access levels in one class, on purpose
     private int employeeId;     // only visible inside this class
     String department;          // default access - only visible inside same package
     protected double salary;    // visible in same package + subclasses in other packages
     public String designation; // visible everywhere

     public ASS_2_Employee(int employeeId, String department, double salary, String designation)
     {
         this.employeeId = employeeId;
         this.department = department;
         this.salary = salary;
         this.designation = designation;
     }

     // since employeeId is private, we give a public method so other classes
     // can still read the value safely, without direct access
     public int getEmployeeId()
     {
         return employeeId;
     }
     // same reason for department (default access)
     public String getDepartment()
     {
         return department;
     }

     // same reason for salary (protected access)
     public double getSalary()
     {
         return salary;
     }
 }
