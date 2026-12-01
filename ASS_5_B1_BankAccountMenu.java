import java.sql.*;
 import java.util.Scanner;

 public class ASS_5_B1_BankAccountMenu {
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
                  System.out.println("\n--- Bank Account Menu ---");
                  System.out.println("1. Open Account");
                  System.out.println("2. Display All Accounts");
                  System.out.println("3. Search Account");
                  System.out.println("4. Update Holder Name");
                  System.out.println("5. Delete Account");
                  System.out.println("6. Exit");
                  System.out.print("Enter choice: ");
                  choice = Integer.parseInt(sc.nextLine().trim());

                  switch (choice) {
                      case 1: {
                          System.out.print("Account number: ");
                          long no = Long.parseLong(sc.nextLine().trim());

                          System.out.print("Holder name: ");
                          String name = sc.nextLine().trim();

                          System.out.print("Opening balance: ");
                          double balance =
                              Double.parseDouble(sc.nextLine().trim());

                          if (balance < 0) {
                              System.out.println("Balance cannot be negative.");
                              break;
                          }

                          String sql = "INSERT INTO BankAccount " +
                              "(account_no, holder_name, balance) VALUES (?, ?, ?)";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setLong(1, no);
                              ps.setString(2, name);
                              ps.setDouble(3, balance);

                              ps.executeUpdate();
                              System.out.println("Account opened successfully.");
                          }
                          break;
                      }

                      case 2: {




                          String sql = "SELECT account_no, holder_name, balance " +
                                       "FROM BankAccount ORDER BY account_no";

                          try (
                              Statement st = con.createStatement();
                              ResultSet rs = st.executeQuery(sql)
                          ) {
                              System.out.println("\nAccount No | Holder Name | Balance");
                              while (rs.next()) {
                                  printAccount(rs);
                              }
                          }
                          break;
                      }

                      case 3: {
                          System.out.print("Enter account number to search: ");
                          long no = Long.parseLong(sc.nextLine().trim());

                          String sql = "SELECT account_no, holder_name, balance " +
                                       "FROM BankAccount WHERE account_no = ?";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setLong(1, no);

                                try (ResultSet rs = ps.executeQuery()) {
                                    if (rs.next()) {
                                        printAccount(rs);
                                    } else {
                                        System.out.println("Account not found.");
                                    }
                                }
                          }
                          break;
                      }

                      case 4: {
                          System.out.print("Enter account number: ");
                          long no = Long.parseLong(sc.nextLine().trim());

                          System.out.print("Enter new holder name: ");
                          String name = sc.nextLine().trim();

                          String sql = "UPDATE BankAccount SET holder_name = ? " +
                                       "WHERE account_no = ?";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setString(1, name);
                              ps.setLong(2, no);

                                int rows = ps.executeUpdate();
                                System.out.println(rows == 1
                                    ? "Holder name updated successfully."
                                    : "Account not found.");
                          }
                          break;
                      }

                      case 5: {
                          System.out.print("Enter account number to delete: ");
                          long no = Long.parseLong(sc.nextLine().trim());

                          String sql =
                              "DELETE FROM BankAccount WHERE account_no = ?";

                          try (PreparedStatement ps = con.prepareStatement(sql)) {
                              ps.setLong(1, no);

                                int rows = ps.executeUpdate();
                                System.out.println(rows == 1
                                    ? "Account deleted successfully."
                                    : "Account not found.");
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
             System.out.println("Please enter a valid number.");
         } catch (SQLException e) {
             System.out.println("Database error: " + e.getMessage());
         }
     }

     static void printAccount(ResultSet rs) throws SQLException {
         System.out.printf("%d | %s | Balance: %.2f%n",
             rs.getLong("account_no"),
             rs.getString("holder_name"),
             rs.getDouble("balance"));
     }
 }
