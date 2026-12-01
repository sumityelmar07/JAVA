import java.sql.*;
 import java.util.Scanner;

 public class ASS_5_A1_StudentRecords {
     public static void main(String[] args) {

         String url = "jdbc:postgresql://localhost:5432/college";
         String user = "postgres";
         String password = "YOUR_PASSWORD";

         try (
             Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)
         ) {
             // Insert student details
             System.out.print("Enter Student ID: ");
             int id = sc.nextInt();
             sc.nextLine();

             System.out.print("Enter Student Name: ");
             String name = sc.nextLine();

             System.out.print("Enter Student Marks: ");
             double marks = sc.nextDouble();
             String insertSQL =
                 "INSERT INTO Student (id, name, marks) VALUES (?, ?, ?)";

             try (PreparedStatement ps = con.prepareStatement(insertSQL)) {





                  ps.setInt(1, id);
                  ps.setString(2, name);
                  ps.setDouble(3, marks);

                  int rows = ps.executeUpdate();
                  System.out.println(rows + " student record inserted.");
             }

             // Display all student records using Statement
             String selectSQL = "SELECT * FROM Student";

             try (
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(selectSQL)
             ) {
                 int count = 0;

                  System.out.println("\nID\tName\tMarks");

                  while (rs.next()) {
                      System.out.println(
                          rs.getInt("id") + "\t" +
                          rs.getString("name") + "\t" +
                          rs.getDouble("marks")
                      );
                      count++;
                  }

                  System.out.println("Total students: " + count);
             }

         } catch (SQLException e) {
             System.out.println("Database error: " + e.getMessage());
         }
     }
 }
