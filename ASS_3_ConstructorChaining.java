import java.util.Scanner;

 public class ASS_3_ConstructorChaining {
     static class Product { int productId; String productName; Product(int id,String
     name){productId=id;productName=name;} }
     static class DigitalProduct extends Product { double fileSize; DigitalProduct(int id,String name,double
     size){super(id,name);fileSize=size;} void display(){System.out.printf("Product ID: %d%nProduct Name: %s%nFile Size: %.2f MB%n",productId,productName,fileSize);} }
     public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("Product ID: ");int id=sc.nextInt();sc.nextLine();System.out.print("Product Name: ");String
     n=sc.nextLine();System.out.print("File Size (MB): ");double s=sc.nextDouble();DigitalProduct p=new
     DigitalProduct(id,n,s);System.out.println("\nDigital product:");p.display();sc.close();}
 }
