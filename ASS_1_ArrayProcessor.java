import java.util.Scanner;
 public class ASS_1_ArrayProcessor
 {
     void displayarray(int arr[], int n)
     {
         System.out.println("original array:");
         for(int i=0;i<n;i++)
         {
             System.out.print(arr[i]+" ");
         }
         System.out.println();
     }

     void SecondLargestSmallest(int arr[], int n)
     {
         int largest=arr[0];
         int seclargest = Integer.MIN_VALUE;
         int smallest=arr[0];
         int secsmallest = Integer.MAX_VALUE;
         for(int i=1;i<n;i++)
         {
             if(arr[i]>largest)
             {
                 largest=arr[i];
             }
             if (arr[i] < smallest)
             {
                 smallest = arr[i];
             }
         }

         for(int i=0;i<n;i++)
         {
             if(arr[i] != largest && arr[i] > seclargest)
             {
                 seclargest=arr[i];
             }
         }
         for (int i = 0; i < n; i++)
         {
             if (arr[i] != smallest && arr[i] < secsmallest)
             {
                 secsmallest = arr[i];
             }
         }

         if (seclargest == Integer.MIN_VALUE)
         {
              System.out.println("Second Largest Distinct Element : Not found");
         }
         else
         {
              System.out.println("Second Largest Distinct Element : " + seclargest);
         }

         if (secsmallest == Integer.MAX_VALUE)
         {
              System.out.println("Second Smallest Distinct Element: Not found (all elements are same)");
         }
         else
         {
              System.out.println("Second Smallest Distinct Element : " + secsmallest);
         }
     }

     void findDuplicates(int[] arr, int n)
     {
         boolean[] counted = new boolean[n];

         System.out.println("\n----- Duplicate Elements and Frequencies -----");
         boolean anyDuplicate = false;

         for (int i = 0; i < n; i++)
         {
             if (counted[i])





             {
                  continue;
             }

             int count = 1;
             for (int j = i + 1; j < n; j++)
             {
                 if (arr[i] == arr[j])
                 {
                     count++;
                     counted[j] = true;
                 }
             }

             if (count > 1)
             {
                 System.out.println(arr[i] + " occurs " + count + " times");
                 anyDuplicate = true;
             }
         }

         if (!anyDuplicate)
         {
             System.out.println("No duplicate elements found.");
         }
     }

     static void countUniqueElements(int[] arr, int n)
     {
         int uniqueCount = 0;

         for (int i = 0; i < n; i++)
         {
             boolean isFirstOccurrence = true;

             for (int j = 0; j < i; j++)
             {
                 if (arr[i] == arr[j])
                 {
                     isFirstOccurrence = false;
                     break;
                 }
             }

             if (isFirstOccurrence)
             {
                 uniqueCount++;
             }
         }

         System.out.println("\n----- Unique Elements Count -----");
         System.out.println("Number of Unique Elements: " + uniqueCount);
     }

     public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);
         System.out.println("enter the no. of elements:");
         int n = sc.nextInt();
         int arr[]=new int[n];
         System.out.println("enter " + n + " elements:");
         for(int i=0;i<n;i++)
         {
             arr[i]=sc.nextInt();

         }
         ASS_1_ArrayProcessor ap = new ASS_1_ArrayProcessor();
         ap.displayarray(arr, n);

         ap.SecondLargestSmallest(arr, n);

         ap.findDuplicates(arr, n);
         countUniqueElements(arr, n);

     }
 }
