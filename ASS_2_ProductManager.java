import java.util.Scanner;

 class Product
 {
     int productId;
     String productName;
     double price;

     // Constructor 1: No information
     Product()
     {
         productId = 0;
         productName = "Unknown";
         price = 0.0;
     }

     // Constructor 2: Product ID and Name only
     Product(int productId, String productName)
     {
         this.productId = productId;
         this.productName = productName;
         this.price = 0.0;
     }

     // Constructor 3: Full details
     Product(int productId, String productName, double price)
     {




         this.productId = productId;
         this.productName = productName;
         this.price = price;
     }

     void display()
     {
         System.out.println("Product ID   : " + productId);
         System.out.println("Product Name : " + productName);
         System.out.println("Price        : " + price);
     }
 }

 public class ASS_2_ProductManager
 {
     public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);

         // Using constructor 1
         Product p1 = new Product();
         System.out.println("----- Product 1 (No Info) -----");
         p1.display();

         // Using constructor 2
         System.out.println("\nEnter Product ID and Name for Product 2:");
         System.out.print("Product ID: ");
         int id2 = sc.nextInt();
         sc.nextLine();
         System.out.print("Product Name: ");
         String name2 = sc.nextLine();

         Product p2 = new Product(id2, name2);
         System.out.println("\n----- Product 2 (ID and Name) -----");
         p2.display();

         // Using constructor 3
         System.out.println("\nEnter full details for Product 3:");
         System.out.print("Product ID: ");
         int id3 = sc.nextInt();
         sc.nextLine();
         System.out.print("Product Name: ");
         String name3 = sc.nextLine();
         System.out.print("Price: ");
         double price3 = sc.nextDouble();

         Product p3 = new Product(id3, name3, price3);
         System.out.println("\n----- Product 3 (Full Details) -----");
         p3.display();

         sc.close();
     }
 }
