import java.util.*;
 public class ASS_4_CollegeAcademicManagement {
   static class Student {int rollNo;String name,department;double percentage;Student(int r,String n,String
       d,double p){rollNo=r;name=n;department=d;percentage=p;}public String toString(){return rollNo+" | "+name+" | "+department+" | "+percentage+"%";}}
   static void print(String title,Collection<?> c){System.out.println("\n"+title);for(Object
       x:c)System.out.println(x);}
   public static void main(String[] args){
     ArrayList<Student> list=new ArrayList<>();list.add(new Student(103,"Riya","CS",78));list.add(new
       Student(101,"Aarav","IT",92));list.add(new Student(104,"Neha","CS",85));list.add(new
       Student(102,"Kabir","AI",88));
     LinkedHashSet<String> departments=new LinkedHashSet<>();for(Student s:list)departments.add(s.department);
     TreeSet<String> sortedDepartments=new TreeSet<>(departments);
     HashMap<Integer,Student> byRoll=new HashMap<>();for(Student s:list)byRoll.put(s.rollNo,s);
     TreeSet<Integer> uniqueRolls=new TreeSet<>(byRoll.keySet());
     LinkedList<Student> dequeStudents=new LinkedList<>(list);
     PriorityQueue<Student> revaluation=new
       PriorityQueue<>(Comparator.comparingDouble(s->s.percentage));revaluation.addAll(list);
     ArrayList<Student> byPercentage=new
       ArrayList<>(list);byPercentage.sort(Comparator.comparingDouble((Student s)->s.percentage).reversed());
     ArrayList<Student> byName=new
       ArrayList<>(list);byName.sort(Comparator.comparing(s->s.name,String.CASE_INSENSITIVE_ORDER));
     print("1. Registration order / index access (ArrayList)",list);System.out.println("Student at index 2: "+list.get(2));
     print("2. Unique departments (LinkedHashSet)",departments);print("3. Alphabetical departments (TreeSet)",sortedDepartments);
     System.out.println("\n4. Roll number -> Student (HashMap): "+byRoll);print("5. Unique roll numbers ascending (TreeSet)",uniqueRolls);
     System.out.println("\n6. LinkedList supports both-end operations: first="+dequeStudents.getFirst()+", last="+dequeStudents.getLast());
     System.out.println("7. Priority revaluation queue (lowest percentage first):");while(!revaluation.isEmpty())System.out.println(revaluation.poll());
     print("8a. Percentage descending",byPercentage);print("8b. Name alphabetical",byName);
     Iterator<Student> it=list.iterator();while(it.hasNext())if(it.next().percentage<80)it.remove();print("9. After removing percentage below 80",list);
     ListIterator<Student> li=list.listIterator();System.out.println("\n10. Forward traversal:");while(li.hasNext())System.out.println(li.next());System.out.println("Backward traversal:");while(li.hasPrevious())System.out.println(li.previous());
   }
 }
