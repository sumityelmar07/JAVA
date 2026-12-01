import java.sql.*;
 import java.util.Scanner;

 public class ASS_5_A2_BookManager {
     public static void main(String[] args) {

         String url = "jdbc:postgresql://localhost:5432/college";
         String user = "postgres";
         String password = "YOUR_PASSWORD";

         try (
             Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)
         ) {
             // Insert book details
             System.out.print("Enter Book ID: ");
             int id = sc.nextInt();
             sc.nextLine();

             System.out.print("Enter Book Title: ");
             String title = sc.nextLine();

             System.out.print("Enter Author Name: ");
             String author = sc.nextLine();
             System.out.print("Enter Book Price: ");
             double price = sc.nextDouble();

             String insertSQL =
                 "INSERT INTO Book (book_id, title, author, price) " +
                 "VALUES (?, ?, ?, ?)";

             try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                 ps.setInt(1, id);
                 ps.setString(2, title);
                 ps.setString(3, author);
                 ps.setDouble(4, price);
                 ps.executeUpdate();




                  System.out.println("Book inserted successfully.");
             }

             // Search book by ID
             System.out.print("\nEnter Book ID to search: ");
             int searchId = sc.nextInt();

             String searchSQL =
                 "SELECT * FROM Book WHERE book_id = ?";

             try (PreparedStatement ps = con.prepareStatement(searchSQL)) {
                 ps.setInt(1, searchId);

                  try (ResultSet rs = ps.executeQuery()) {
                      if (rs.next()) {
                          System.out.println("\nBook Found!");
                          System.out.println("Book ID: " +
                               rs.getInt("book_id"));
                          System.out.println("Title: " +
                               rs.getString("title"));
                          System.out.println("Author: " +
                               rs.getString("author"));
                          System.out.println("Price: " +
                               rs.getDouble("price"));
                      } else {
                          System.out.println("Book not found.");
                      }
                  }
             }

             // Display all books using Statement
             String selectSQL = "SELECT * FROM Book";

             try (
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(selectSQL)
             ) {
                 System.out.println("\nAll Books:");

                  while (rs.next()) {
                      System.out.println(
                          rs.getInt("book_id") + " | " +
                          rs.getString("title") + " | " +
                          rs.getString("author") + " | " +
                          rs.getDouble("price")
                      );
                  }
             }

         } catch (SQLException e) {
             System.out.println("Database error: " + e.getMessage());
         }
     }
 }
