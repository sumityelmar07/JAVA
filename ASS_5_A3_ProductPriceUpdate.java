import java.sql.*;
 import java.util.Scanner;

 public class ASS_5_A3_ProductPriceUpdate {
     public static void main(String[] args) {

         String url = "jdbc:postgresql://localhost:5432/college";
         String user = "postgres";
         String password = "YOUR_PASSWORD";

         try (
             Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)
         ) {
             // Insert product details
             System.out.print("Enter Product ID: ");
             int id = sc.nextInt();
             sc.nextLine();

             System.out.print("Enter Product Name: ");
             String name = sc.nextLine();

             System.out.print("Enter Product Price: ");
             double price = sc.nextDouble();
             String insertSQL =
                 "INSERT INTO Product (product_id, product_name, price) " +
                 "VALUES (?, ?, ?)";

             try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                 ps.setInt(1, id);
                 ps.setString(2, name);
                 ps.setDouble(3, price);

                  ps.executeUpdate();
                  System.out.println("Product inserted successfully.");
             }

             // Update product price
             System.out.print("\nEnter Product ID to update: ");
             int updateId = sc.nextInt();

             System.out.print("Enter New Price: ");
             double newPrice = sc.nextDouble();

             String updateSQL =
                 "UPDATE Product SET price = ? WHERE product_id = ?";

             try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
                 ps.setDouble(1, newPrice);
                 ps.setInt(2, updateId);

                  int rows = ps.executeUpdate();

                  System.out.println("Rows affected: " + rows);

                  if (rows == 0) {
                      System.out.println("Product not found.");
                  } else {
                      System.out.println("Price updated successfully.");
                  }
             }

             // Display updated product details
             String selectSQL =
                 "SELECT * FROM Product WHERE product_id = ?";

             try (PreparedStatement ps = con.prepareStatement(selectSQL)) {
                 ps.setInt(1, updateId);

                  try (ResultSet rs = ps.executeQuery()) {
                      if (rs.next()) {
                          System.out.println("\nUpdated Product Details:");
                          System.out.println("Product ID: " +
                              rs.getInt("product_id"));
                          System.out.println("Product Name: " +





                              rs.getString("product_name"));
                          System.out.println("Price: " +
                              rs.getDouble("price"));
                      }
                  }
             }

         } catch (SQLException e) {
             System.out.println("Database error: " + e.getMessage());
         }
     }
 }
