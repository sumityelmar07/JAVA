import java.util.Scanner;
 public class ASS_3_ShapePolymorphism {
     static abstract class Shape { abstract double area(); void display(){System.out.println("This is a shape.");} }
     static class Circle extends Shape { double r; Circle(double r){this.r=r;} double area(){return
     Math.PI*r*r;} }
     static class Rectangle extends Shape { double l,w; Rectangle(double l,double w){this.l=l;this.w=w;}
     double area(){return l*w;} }
     public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("Circle radius: ");double r=sc.nextDouble();System.out.print("Rectangle length and width: ");double
     l=sc.nextDouble(),w=sc.nextDouble();Shape s=new Circle(r);s.display();System.out.printf("Circle area: %.2f%n",s.area());s=new Rectangle(l,w);s.display();System.out.printf("Rectangle area: %.2f%n",s.area());sc.close();}
 }
