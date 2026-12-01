
 import java.sql.*;
 import java.util.Scanner;

 public class ASS_5_C1_PatientManagement {

     static final String URL =
             "jdbc:postgresql://localhost:5432/college";
     static final String USER = "postgres";
     static final String PASSWORD = "YOUR_PASSWORD";

     static Scanner sc = new Scanner(System.in);

     public static void main(String[] args) {

         try (Connection con =
                      DriverManager.getConnection(URL, USER, PASSWORD)) {

             System.out.println("Connected to PostgreSQL successfully!");

             int choice;

             do {
                  System.out.println("\n===== PATIENT MANAGEMENT SYSTEM =====");
                  System.out.println("1. Register Patient");
                  System.out.println("2. Display All Patients");
                  System.out.println("3. Search Patient by ID");




                  System.out.println("4. Update Disease and Consultation Fee");
                  System.out.println("5. Delete Patient");
                  System.out.println("6. Display Patients by Minimum Fee");
                  System.out.println("7. Exit");
                  System.out.print("Enter your choice: ");

                  choice = readInt();

                  switch (choice) {
                      case 1:
                          registerPatient(con);
                          break;

                      case 2:
                          displayAllPatients(con);
                          break;

                      case 3:
                          searchPatient(con);
                          break;

                      case 4:
                          updatePatient(con);
                          break;

                      case 5:
                          deletePatient(con);
                          break;

                      case 6:
                          displayPatientsByFee(con);
                          break;

                      case 7:
                          System.out.println("Exiting Patient Management System.");
                          break;

                      default:
                          System.out.println("Invalid choice. Try again.");
                  }

             } while (choice != 7);

         } catch (SQLException e) {
             System.out.println("Database error: " + e.getMessage());
         }
     }

     // Read an integer safely
     static int readInt() {
         while (!sc.hasNextInt()) {
             System.out.print("Enter a valid integer: ");
             sc.next();
         }

         int value = sc.nextInt();
         sc.nextLine();
         return value;
     }

     // Read a decimal number safely
     static double readDouble() {
         while (!sc.hasNextDouble()) {
             System.out.print("Enter a valid number: ");
             sc.next();
         }

         double value = sc.nextDouble();
         sc.nextLine();
         return value;
     }

     // 1. Register a new patient
     static void registerPatient(Connection con) throws SQLException {

         System.out.print("Enter Patient ID: ");





         int id = readInt();

         System.out.print("Enter Patient Name: ");
         String name = sc.nextLine();

         System.out.print("Enter Age: ");
         int age = readInt();

         System.out.print("Enter Disease: ");
         String disease = sc.nextLine();

         System.out.print("Enter Consultation Fee: ");
         double fee = readDouble();

         if (id <= 0 || age < 0 || fee < 0
                 || name.trim().isEmpty()
                 || disease.trim().isEmpty()) {
             System.out.println("Invalid patient details.");
             return;
         }

         String sql = "INSERT INTO Patient " +
                 "(patient_id, patient_name, age, disease, consultation_fee) " +
                 "VALUES (?, ?, ?, ?, ?)";

         try (PreparedStatement ps = con.prepareStatement(sql)) {
             ps.setInt(1, id);
             ps.setString(2, name);
             ps.setInt(3, age);
             ps.setString(4, disease);
             ps.setDouble(5, fee);

             int rows = ps.executeUpdate();

             if (rows > 0) {
                 System.out.println("Patient registered successfully.");
             }
         } catch (SQLException e) {
             if ("23505".equals(e.getSQLState())) {
                 System.out.println("Patient ID already exists.");
             } else {
                 throw e;
             }
         }
     }

     // 2. Display all patients using Statement and ResultSet
     static void displayAllPatients(Connection con) throws SQLException {

         String sql = "SELECT * FROM Patient ORDER BY patient_id";

         try (Statement st = con.createStatement();
              ResultSet rs = st.executeQuery(sql)) {

             printHeader();

             boolean found = false;

             while (rs.next()) {
                 found = true;
                 printPatient(rs);
             }

             if (!found) {
                 System.out.println("No patient records found.");
             }
         }
     }

     // 3. Search for a patient by ID
     static void searchPatient(Connection con) throws SQLException {

         System.out.print("Enter Patient ID to search: ");
         int id = readInt();

         String sql = "SELECT * FROM Patient WHERE patient_id = ?";





         try (PreparedStatement ps = con.prepareStatement(sql)) {
             ps.setInt(1, id);

             try (ResultSet rs = ps.executeQuery()) {
                 if (rs.next()) {
                     printHeader();
                     printPatient(rs);
                 } else {
                     System.out.println("Patient not found.");
                 }
             }
         }
     }

     // 4. Update disease and consultation fee
     static void updatePatient(Connection con) throws SQLException {

         System.out.print("Enter Patient ID to update: ");
         int id = readInt();

         System.out.print("Enter New Disease: ");
         String disease = sc.nextLine();

         System.out.print("Enter New Consultation Fee: ");
         double fee = readDouble();

         if (disease.trim().isEmpty() || fee < 0) {
             System.out.println("Invalid disease or consultation fee.");
             return;
         }

         String sql = "UPDATE Patient " +
                 "SET disease = ?, consultation_fee = ? " +
                 "WHERE patient_id = ?";

         try (PreparedStatement ps = con.prepareStatement(sql)) {
             ps.setString(1, disease);
             ps.setDouble(2, fee);
             ps.setInt(3, id);

             int rows = ps.executeUpdate();

             if (rows > 0) {
                 System.out.println("Patient details updated successfully.");
             } else {
                 System.out.println("Patient ID not found.");
             }
         }
     }

     // 5. Delete a patient by ID
     static void deletePatient(Connection con) throws SQLException {

         System.out.print("Enter Patient ID to delete: ");
         int id = readInt();

         String sql = "DELETE FROM Patient WHERE patient_id = ?";

         try (PreparedStatement ps = con.prepareStatement(sql)) {
             ps.setInt(1, id);

             int rows = ps.executeUpdate();

             if (rows > 0) {
                 System.out.println("Patient deleted successfully.");
             } else {
                 System.out.println("Patient ID not found.");
             }
         }
     }

     // 6. Display patients whose fee is greater than the given amount
     static void displayPatientsByFee(Connection con)
             throws SQLException {

         System.out.print("Enter minimum consultation fee: ");





           double fee = readDouble();

           if (fee < 0) {
               System.out.println("Fee cannot be negative.");
               return;
           }

           String sql = "SELECT * FROM Patient " +
                   "WHERE consultation_fee > ? " +
                   "ORDER BY consultation_fee DESC";

           try (PreparedStatement ps = con.prepareStatement(sql)) {
               ps.setDouble(1, fee);

               try (ResultSet rs = ps.executeQuery()) {
                   printHeader();

                   boolean found = false;

                   while (rs.next()) {
                       found = true;
                       printPatient(rs);
                   }

                   if (!found) {
                       System.out.println(
                               "No patients found with a fee greater than "
                                       + fee);
                   }
               }
           }
       }

       // Print table headings
       static void printHeader() {
           System.out.printf("%-10s %-20s %-6s %-20s %-12s%n",
                   "ID", "Name", "Age", "Disease", "Fee");
           System.out.println(
                   "-----------------------------------------------------------------------");
       }

       // Print one patient record
       static void printPatient(ResultSet rs) throws SQLException {
           System.out.printf("%-10d %-20s %-6d %-20s %-12.2f%n",
                   rs.getInt("patient_id"),
                   rs.getString("patient_name"),
                   rs.getInt("age"),
                   rs.getString("disease"),
                   rs.getDouble("consultation_fee"));
       }
 }
