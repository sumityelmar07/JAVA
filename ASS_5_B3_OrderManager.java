import java.sql.*;
 import java.util.Scanner;

 public class ASS_5_B3_OrderManager {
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
                  System.out.println("\n--- Order Management ---");
                  System.out.println("1. Insert Order");
                  System.out.println("2. Display All Orders");
                  System.out.println("3. Search Order");
                  System.out.println("4. Update Order");
                  System.out.println("5. Delete Order");
                  System.out.println("6. Exit");
                  System.out.print("Enter choice: ");
                  choice = Integer.parseInt(sc.nextLine().trim());

                  switch (choice) {
                      case 1: {
                          System.out.print("Order ID: ");
                          int id = Integer.parseInt(sc.nextLine().trim());

                          System.out.print("Customer name: ");
                          String customer = sc.nextLine().trim();

                          System.out.print("Product name: ");
                          String product = sc.nextLine().trim();

                          System.out.print("Quantity: ");
                          int qty = Integer.parseInt(sc.nextLine().trim());

                          System.out.print("Total amount: ");
                          double amount =
                              Double.parseDouble(sc.nextLine().trim());

                          if (qty <= 0 || amount < 0) {
                              System.out.println(
                                  "Quantity must be positive and amount non-negative."
                              );
                              break;
                          }

                          String sql = "INSERT INTO Orders " +
                              "(order_id, customer_name, product_name, quantity, total_amount) " +
                              "VALUES (?, ?, ?, ?, ?)";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setInt(1, id);
                              ps.setString(2, customer);
                              ps.setString(3, product);
                              ps.setInt(4, qty);
                              ps.setDouble(5, amount);

                              ps.executeUpdate();
                              System.out.println("Order inserted successfully.");
                          }




                          break;
                      }

                      case 2: {
                          // Statement: fixed SQL query without user parameters.
                          String sql = "SELECT * FROM Orders ORDER BY order_id";

                          try (
                              Statement st = con.createStatement();
                              ResultSet rs = st.executeQuery(sql)
                          ) {
                              System.out.println(
                                  "\nID | Customer | Product | Quantity | Total Amount"
                              );

                              while (rs.next()) {
                                  printOrder(rs);
                              }
                          }
                          break;
                      }

                      case 3: {
                          // PreparedStatement: searches using a user-supplied ID.
                          System.out.print("Order ID to search: ");
                          int id = Integer.parseInt(sc.nextLine().trim());

                          String sql = "SELECT * FROM Orders WHERE order_id = ?";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setInt(1, id);

                              try (ResultSet rs = ps.executeQuery()) {
                                  if (rs.next()) {
                                      printOrder(rs);
                                  } else {
                                      System.out.println("Order not found.");
                                  }
                              }
                          }
                          break;
                      }

                      case 4: {
                          System.out.print("Order ID to update: ");
                          int id = Integer.parseInt(sc.nextLine().trim());

                          System.out.print("New quantity: ");
                          int qty = Integer.parseInt(sc.nextLine().trim());

                          System.out.print("New total amount: ");
                          double amount =
                              Double.parseDouble(sc.nextLine().trim());

                          if (qty <= 0 || amount < 0) {
                              System.out.println("Invalid quantity or amount.");
                              break;
                          }

                          String sql = "UPDATE Orders SET quantity = ?, " +
                                       "total_amount = ? WHERE order_id = ?";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setInt(1, qty);
                              ps.setDouble(2, amount);
                              ps.setInt(3, id);

                              int rows = ps.executeUpdate();

                              System.out.println(rows == 1
                                  ? "Order updated successfully."
                                  : "Order not found.");
                          }
                          break;
                      }
                      case 5: {





                           System.out.print("Order ID to delete: ");
                           int id = Integer.parseInt(sc.nextLine().trim());

                           String sql = "DELETE FROM Orders WHERE order_id = ?";

                           try (PreparedStatement ps = con.prepareStatement(sql)) {
                               ps.setInt(1, id);

                               int rows = ps.executeUpdate();

                               System.out.println(rows == 1
                                   ? "Order deleted successfully."
                                   : "Order not found.");
                           }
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
         }
     }

     static void printOrder(ResultSet rs) throws SQLException {
         System.out.printf("%d | %s | %s | Quantity: %d | Amount: %.2f%n",
             rs.getInt("order_id"),
             rs.getString("customer_name"),
             rs.getString("product_name"),
             rs.getInt("quantity"),
             rs.getDouble("total_amount"));
     }
 }
