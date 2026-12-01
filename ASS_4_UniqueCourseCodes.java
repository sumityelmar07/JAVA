import java.util.*;
 public class ASS_4_UniqueCourseCodes {
   public static void main(String[] args){Scanner sc=new Scanner(System.in);Set<String> courses=new
      HashSet<>();System.out.print("Number of course codes: ");int n=sc.nextInt();sc.nextLine();for(int
      i=0;i<n;i++){System.out.print("Course code "+(i+1)+": ");courses.add(sc.nextLine().trim().toUpperCase());}boolean
      added=courses.add("JAVA");System.out.println("Adding duplicate JAVA again changed set: "+added);System.out.println("Course codes: "+courses);System.out.println("DBMS present: "+courses.contains("DBMS"));System.out.println("Unique course codes: "+courses.size());sc.close();}
 }
