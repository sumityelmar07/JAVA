import java.util.*;
 public class ASS_4_EmployeeDeque {
   public static void main(String[] args){Scanner sc=new Scanner(System.in);Deque<String> q=new
      LinkedList<>();System.out.print("Number of employees: ");int n=sc.nextInt();sc.nextLine();for(int
      i=0;i<n;i++){System.out.print("Employee "+(i+1)+": ");q.addLast(sc.nextLine());}q.addFirst("Kiran");q.ad
      dLast("Meera");if(!q.isEmpty())q.removeFirst();if(!q.isEmpty())q.removeLast();System.out.println("Final collection using Iterator:");Iterator<String>
      it=q.iterator();while(it.hasNext())System.out.println(it.next());System.out.println("Final collection: "+q);System.out.println("Size: "+q.size());sc.close();}
 }
