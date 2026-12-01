public class ASS_3_LibraryMembershipSystem {
     static abstract class Member { int memberId,borrowingLimit; String memberName; Member(int id,String
     n,int limit){memberId=id;memberName=n;borrowingLimit=limit;} void display(){System.out.printf("ID: %d | Name: %s | Limit: %d",memberId,memberName,borrowingLimit);} abstract void showBorrowingStatus(); }
     interface Borrowable { void showBorrowingStatus(); }
     static class StudentMember extends Member implements Borrowable { int borrowed; StudentMember(int
     id,String n,int l,int b){super(id,n,l);borrowed=b;} public void
     showBorrowingStatus(){System.out.println(" | Borrowed: "+borrowed+" | Status: "+(borrowed<borrowingLimit?"Can borrow":"Limit reached"));} }
     static class FacultyMember extends Member implements Borrowable { int borrowed; FacultyMember(int
     id,String n,int l,int b){super(id,n,l);borrowed=b;} public void
     showBorrowingStatus(){System.out.println(" | Borrowed: "+borrowed+" | Status: "+(borrowed<borrowingLimit?"Can borrow":"Limit reached"));} }
     public static void main(String[] args){Member a=new StudentMember(101,"Aarav",3,2),b=new
     FacultyMember(201,"Dr. Mehta",10,4);a.display();a.showBorrowingStatus();b.display();b.showBorrowingStatus();}
 }
