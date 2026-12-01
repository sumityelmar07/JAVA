import java.util.*;
 public class ASS_4_StudentRecordMap {
   static class Student {int tno;String name;double marks;Student(int t,String n,double
      m){tno=t;name=n;marks=m;}void display(){System.out.printf("%d -> %s, %.1f%n",tno,name,marks);}public
      String toString(){return name+" ("+marks+")";}}
   public static void main(String[] args){Map<Integer,Student> map=new LinkedHashMap<>();map.put(101,new
      Student(101,"Aarav",82));map.put(102,new Student(102,"Riya",79));map.put(103,new
      Student(103,"Kabir",91));map.put(104,new Student(104,"Neha",86));System.out.println("Student 103:");map.get(103).display();map.put(102,new
      Student(102,"Anaya",88.0));map.remove(104);System.out.println("Final student-number/student-record pairs:");for(Map.Entry<Integer,Student> e:map.entrySet())System.out.println(e.getKey()+" -> "+e.getValue());}
 }
