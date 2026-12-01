import java.util.Scanner;
 public class ASS_3_MethodOverloading {
     static class Calculator { int calculate(int a,int b){return a+b;} int calculate(int a,int b,int
     c){return a+b+c;} double calculate(double a,double b){return a+b;} }
     public static void main(String[] args){Scanner sc=new Scanner(System.in);Calculator c=new
     Calculator();System.out.print("Two integers: ");int
     a=sc.nextInt(),b=sc.nextInt();System.out.print("Three integers: ");int
     x=sc.nextInt(),y=sc.nextInt(),z=sc.nextInt();System.out.print("Two doubles: ");double
     p=sc.nextDouble(),q=sc.nextDouble();System.out.println("Two-int sum: "+c.calculate(a,b));System.out.println("Three-int sum: "+c.calculate(x,y,z));System.out.println("Two- double sum: "+c.calculate(p,q));sc.close();}
 }
