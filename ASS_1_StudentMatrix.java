import java.util.Scanner;

 public class ASS_1_StudentMatrix
 {
     public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);

         System.out.println("Enter number of students (N):");
         int n = sc.nextInt();
         System.out.println("Enter number of subjects (M):");
         int m = sc.nextInt();

         int[][] marks = new int[n][m];
         String[] studentNames = new String[n];

         // Input marks
         for (int i = 0; i < n; i++)
         {
             System.out.println("\nEnter details for Student " + (i + 1));
             sc.nextLine();
             System.out.print("Name: ");
             studentNames[i] = sc.nextLine();

             for (int j = 0; j < m; j++)
             {
                 System.out.print("Marks in Subject " + (j + 1) + ": ");
                 marks[i][j] = sc.nextInt();
             }
         }

         // a) Display marks in tabular form
         System.out.println("\n----- Student Marks Table -----");
         System.out.print("Name\t\t");
         for (int j = 0; j < m; j++)
         {
             System.out.print("Sub" + (j + 1) + "\t");
         }
         System.out.println("Total\tAverage");

         double[] totalMarks = new double[n];
         double[] averageMarks = new double[n];

         for (int i = 0; i < n; i++)
         {
             int total = 0;
             System.out.print(studentNames[i] + "\t\t");

             for (int j = 0; j < m; j++)
             {
                 System.out.print(marks[i][j] + "\t");
                 total += marks[i][j];
             }

             totalMarks[i] = total;
             averageMarks[i] = (double) total / m;

             System.out.print(total + "\t" + String.format("%.2f", averageMarks[i]));
             System.out.println();
         }

         // b) Average marks per subject, highest total student, highest average subject
         double[] subjectAverage = new double[m];

         for (int j = 0; j < m; j++)
         {
             int subTotal = 0;
             for (int i = 0; i < n; i++)
             {
                 subTotal += marks[i][j];
             }
             subjectAverage[j] = (double) subTotal / n;
         }

         System.out.println("\n----- Subject-wise Average -----");





         for (int j = 0; j < m; j++)
         {
             System.out.println("Subject " + (j + 1) + " Average: " + String.format("%.2f",
     subjectAverage[j]));
         }

         int topStudentIndex = 0;
         for (int i = 1; i < n; i++)
         {
             if (totalMarks[i] > totalMarks[topStudentIndex])
             {
                 topStudentIndex = i;
             }
         }
         System.out.println("\nStudent with Highest Total Marks: " + studentNames[topStudentIndex] + " (" +
     totalMarks[topStudentIndex] + ")");

         int topSubjectIndex = 0;
         for (int j = 1; j < m; j++)
         {
             if (subjectAverage[j] > subjectAverage[topSubjectIndex])
             {
                 topSubjectIndex = j;
             }
         }
         System.out.println("Subject with Highest Average: Subject " + (topSubjectIndex + 1) + " (" +
     String.format("%.2f", subjectAverage[topSubjectIndex]) + ")");

         // c) Students who failed (assume passing mark = 35), highest mark per subject
         System.out.println("\n----- Failed Students (marks < 35 in any subject) -----");
         boolean anyFailed = false;

         for (int i = 0; i < n; i++)
         {
             boolean failed = false;
             for (int j = 0; j < m; j++)
             {
                 if (marks[i][j] < 35)
                 {
                     failed = true;
                 }
             }
             if (failed)
             {
                 System.out.println(studentNames[i] + " has failed in one or more subjects.");
                 anyFailed = true;
             }
         }

         if (!anyFailed)
         {
             System.out.println("No students have failed.");
         }

         System.out.println("\n----- Highest Mark in Each Subject -----");
         for (int j = 0; j < m; j++)
         {
             int highestMark = marks[0][j];
             int highestStudent = 0;

             for (int i = 1; i < n; i++)
             {
                 if (marks[i][j] > highestMark)
                 {
                     highestMark = marks[i][j];
                     highestStudent = i;
                 }
             }

             System.out.println("Subject " + (j + 1) + ": " + highestMark + " by " +
     studentNames[highestStudent]);
         }

         // d) Display result in descending order of total marks (no built-in sort)
         System.out.println("\n----- Final Result (Descending Order of Total Marks) -----");
         int[] rankOrder = new int[n];





         boolean[] used = new boolean[n];

         for (int rank = 0; rank < n; rank++)
         {
             int maxIndex = -1;

             for (int i = 0; i < n; i++)
             {
                 if (!used[i])
                 {
                     if (maxIndex == -1 || totalMarks[i] > totalMarks[maxIndex])
                     {
                         maxIndex = i;
                     }
                 }
             }

             rankOrder[rank] = maxIndex;
             used[maxIndex] = true;
         }

         System.out.print("Rank\tName\t\t");
         for (int j = 0; j < m; j++)
         {
             System.out.print("Sub" + (j + 1) + "\t");
         }
         System.out.println("Total\tAverage");

         for (int rank = 0; rank < n; rank++)
         {
             int idx = rankOrder[rank];
             System.out.print((rank + 1) + "\t" + studentNames[idx] + "\t\t");

             for (int j = 0; j < m; j++)
             {
                 System.out.print(marks[idx][j] + "\t");
             }

             System.out.println(totalMarks[idx] + "\t" + String.format("%.2f", averageMarks[idx]));
         }
     }
 }
