import java.sql.*;
 import java.util.Scanner;

 public class ASS_5_B2_EmployeeResultSet {
     static final String URL = "jdbc:postgresql://localhost:5432/college";
     static final String USER = "postgres";
     static final String PASSWORD = "YOUR_PASSWORD";

     public static void main(String[] args) {
         try (
             Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(URL, USER, PASSWORD)
         ) {
             int choice;

             do {
                  System.out.println("\n--- Employee Management ---");
                  System.out.println("1. Insert Employee");
                  System.out.println("2. Display All Employees");
                  System.out.println("3. Search Employee");
                  System.out.println("4. Update Department and Salary");
                  System.out.println("5. Delete Employee");
                  System.out.println("6. Exit");
                  System.out.print("Enter choice: ");
                  choice = Integer.parseInt(sc.nextLine().trim());

                  switch (choice) {
                      case 1: {
                          System.out.print("Employee ID: ");
                          int id = Integer.parseInt(sc.nextLine().trim());

                          System.out.print("Employee name: ");
                          String name = sc.nextLine().trim();

                          System.out.print("Department: ");
                          String dept = sc.nextLine().trim();

                          System.out.print("Salary: ");
                          double salary =
                              Double.parseDouble(sc.nextLine().trim());

                          if (salary < 0) {
                              System.out.println("Salary cannot be negative.");
                              break;
                          }

                          String sql = "SELECT emp_id, emp_name, department, salary " +
                                       "FROM Employee";

                          try (




                                Statement st = con.createStatement(
                                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                                    ResultSet.CONCUR_UPDATABLE
                                );
                                ResultSet rs = st.executeQuery(sql)
                          ) {
                                rs.moveToInsertRow();

                                rs.updateInt("emp_id", id);
                                rs.updateString("emp_name", name);
                                rs.updateString("department", dept);
                                rs.updateDouble("salary", salary);

                                rs.insertRow();
                                rs.moveToCurrentRow();

                              System.out.println("Employee inserted successfully.");
                          }
                          break;
                      }

                      case 2: {
                          String sql = "SELECT emp_id, emp_name, department, salary " +
                                       "FROM Employee ORDER BY emp_id";

                          try (
                              Statement st = con.createStatement();
                              ResultSet rs = st.executeQuery(sql)
                          ) {
                              System.out.println("\nID | Name | Department | Salary");

                                while (rs.next()) {
                                    printEmployee(rs);
                                }
                          }
                          break;
                      }

                      case 3: {
                          System.out.print("Enter employee ID to search: ");
                          int id = Integer.parseInt(sc.nextLine().trim());

                          String sql = "SELECT emp_id, emp_name, department, salary " +
                                       "FROM Employee WHERE emp_id = ?";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setInt(1, id);

                                try (ResultSet rs = ps.executeQuery()) {
                                    if (rs.next()) {
                                        printEmployee(rs);
                                    } else {
                                        System.out.println("Employee not found.");
                                    }
                                }
                          }
                          break;
                      }

                      case 4: {
                          System.out.print("Employee ID to update: ");
                          int id = Integer.parseInt(sc.nextLine().trim());

                          System.out.print("New department: ");
                          String dept = sc.nextLine().trim();

                          System.out.print("New salary: ");
                          double salary =
                              Double.parseDouble(sc.nextLine().trim());

                          if (salary < 0) {
                              System.out.println("Salary cannot be negative.");
                              break;
                          }

                          boolean found = false;





                          String sql = "SELECT emp_id, emp_name, department, salary " +
                                       "FROM Employee";

                          try (
                              Statement st = con.createStatement(
                                  ResultSet.TYPE_SCROLL_INSENSITIVE,
                                  ResultSet.CONCUR_UPDATABLE
                              );
                              ResultSet rs = st.executeQuery(sql)
                          ) {
                              while (rs.next()) {
                                  if (rs.getInt("emp_id") == id) {
                                      rs.updateString("department", dept);
                                      rs.updateDouble("salary", salary);
                                      rs.updateRow();

                                          found = true;
                                          break;
                                  }
                              }
                          }

                          System.out.println(found
                              ? "Employee updated successfully."
                              : "Employee not found.");
                          break;
                      }

                      case 5: {
                          System.out.print("Employee ID to delete: ");
                          int id = Integer.parseInt(sc.nextLine().trim());

                          boolean found = false;
                          String sql = "SELECT emp_id, emp_name, department, salary " +
                                       "FROM Employee";

                          try (
                              Statement st = con.createStatement(
                                  ResultSet.TYPE_SCROLL_INSENSITIVE,
                                  ResultSet.CONCUR_UPDATABLE
                              );
                              ResultSet rs = st.executeQuery(sql)
                          ) {
                              while (rs.next()) {
                                  if (rs.getInt("emp_id") == id) {
                                      rs.deleteRow();
                                      found = true;
                                      break;
                                  }
                              }
                          }

                          System.out.println(found
                              ? "Employee deleted successfully."
                              : "Employee not found.");
                          break;
                      }

                      case 6:
                          System.out.println("Exiting program.");
                          break;

                      default:
                          System.out.println("Invalid choice. Try again.");
                  }

             } while (choice != 6);

         } catch (NumberFormatException e) {
             System.out.println("Please enter valid numeric input.");
         } catch (SQLException e) {
             System.out.println("Database error: " + e.getMessage());
             System.out.println("Check your table, database connection, and " +
                                "updatable ResultSet support.");
         }
     }





     static void printEmployee(ResultSet rs) throws SQLException {
         System.out.printf("%d | %s | %s | Salary: %.2f%n",
             rs.getInt("emp_id"),
             rs.getString("emp_name"),
             rs.getString("department"),
             rs.getDouble("salary"));
     }
 }
