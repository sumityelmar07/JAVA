import java.util.Scanner;

 public class ASS_3_HierarchicalInheritance {
     static class Employee { int employeeId; String name; Employee(int id,String n){employeeId=id;name=n;} }
     static class Manager extends Employee { String department; Manager(int id,String n,String
     d){super(id,n);department=d;} void display(){System.out.printf("Manager: %d | %s | Department: %s%n",employeeId,name,department);} }
     static class Developer extends Employee { String programmingLanguage; Developer(int id,String n,String
     p){super(id,n);programmingLanguage=p;} void display(){System.out.printf("Developer: %d | %s | Language: %s%n",employeeId,name,programmingLanguage);} }
     public static void main(String[] args){
          Scanner sc=new Scanner(System.in);
          System.out.println("Manager details"); System.out.print("ID: "); int mi=sc.nextInt(); sc.nextLine();
       System.out.print("Name: "); String mn=sc.nextLine(); System.out.print("Department: "); String
     md=sc.nextLine();
          System.out.println("Developer details"); System.out.print("ID: "); int di=sc.nextInt();
     sc.nextLine(); System.out.print("Name: "); String dn=sc.nextLine(); System.out.print("Programming language: "); String dp=sc.nextLine();
          Manager manager=new Manager(mi,mn,md); Developer developer=new Developer(di,dn,dp);
     System.out.println("\nHierarchical inheritance result:"); manager.display(); developer.display();
     sc.close();
     }
 }
