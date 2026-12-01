import java.util.Scanner;

 public class ASS_3_SingleInheritance {
     static class Person { String name; int age; Person(String name,int age){this.name=name;this.age=age;} }
     static class Student extends Person { int rollNo; double marks; Student(String n,int a,int r,double
     m){super(n,a);rollNo=r;marks=m;} void display(){System.out.printf("Name: %s%nAge: %d%nRoll No: %d%nMarks: %.2f%n",name,age,rollNo,marks);} }
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in); System.out.print("Name: "); String n=sc.nextLine();
         System.out.print("Age: "); int a=sc.nextInt(); System.out.print("Roll No: "); int r=sc.nextInt();
         System.out.print("Marks: "); double m=sc.nextDouble(); Student s=new Student(n,a,r,m);
         System.out.println("\nStudent details (Student extends Person):"); s.display(); sc.close();
     }
 }
