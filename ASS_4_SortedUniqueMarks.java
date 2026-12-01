import java.util.*;
 public class ASS_4_SortedUniqueMarks {
   public static void main(String[] args){Scanner sc=new Scanner(System.in);TreeSet<Integer> marks=new
      TreeSet<>();System.out.print("Number of marks: ");int n=sc.nextInt();for(int
      i=0;i<n;i++){System.out.print("Mark "+(i+1)+": ");marks.add(sc.nextInt());}System.out.println("Ascending unique marks: "+marks);if(!marks.isEmpty()){System.out.println("Smallest: "+marks.first());System.out.println("Largest: "+marks.last());}System.out.println("88 present: "+marks.contains(88));System.out.println("Unique count: "+marks.size());System.out.println("Adding duplicate 78 changed set: "+marks.add(78));System.out.println("Adding duplicate 65 changed set: "+marks.add(65));System.out.println("Final set: "+marks);sc.close();}
 }
