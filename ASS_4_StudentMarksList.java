import java.util.*;
 public class ASS_4_StudentMarksList {
   public static void main(String[] args){Scanner sc=new Scanner(System.in);ArrayList<Integer> marks=new
      ArrayList<>();System.out.print("Number of marks: ");int n=sc.nextInt();for(int
      i=0;i<n;i++){System.out.print("Mark "+(i+1)+": ");marks.add(sc.nextInt());}System.out.println("Marks (for-each):");for(int m:marks)System.out.print(m+" ");System.out.println("\nTotal: "+marks.size());if(marks.size()>2)System.out.println("Mark at index 2: "+marks.get(2));else
      System.out.println("Index 2 is unavailable.");marks.add(88);marks.remove(Integer.valueOf(65));System.out.println("Updated collection: "+marks);sc.close();}
 }
