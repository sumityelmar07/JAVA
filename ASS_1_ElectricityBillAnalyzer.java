import java.util.Scanner;

 public class ASS_1_ElectricityBillAnalyzer
 {
     public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);

         System.out.println("Enter number of consumers (N):");
         int n = sc.nextInt();

         String[] consumerNumber = new String[n];
         String[] consumerName = new String[n];
         Double[] unitsConsumed = new Double[n];
         Double[] ratePerUnit = new Double[n];
         Double[] billAmount = new Double[n];
         String[] category = new String[n];

         for (int i = 0; i < n; i++)
         {
             System.out.println("\nEnter details for Consumer " + (i + 1));
             sc.nextLine();

             System.out.print("Consumer Number: ");
             consumerNumber[i] = sc.nextLine();
             System.out.print("Consumer Name: ");
             consumerName[i] = sc.nextLine();

             double units, rate;

             do
             {
                 System.out.print("Units Consumed: ");
                 units = sc.nextDouble();
                 if (units < 0)
                 {
                     System.out.println("Units cannot be negative! Enter again.");
                 }
             } while (units < 0);

             do
             {
                 System.out.print("Rate per Unit: ");
                 rate = sc.nextDouble();
                 if (rate < 0)
                 {
                     System.out.println("Rate cannot be negative! Enter again.");
                 }
             } while (rate < 0);

             unitsConsumed[i] = Double.valueOf(units);
             ratePerUnit[i] = Double.valueOf(rate);
             billAmount[i] = Double.valueOf(unitsConsumed[i] * ratePerUnit[i]);




             if (unitsConsumed[i] <= 200)
             {
                  category[i] = "Low";
             }
             else if (unitsConsumed[i] <= 500)
             {
                  category[i] = "Moderate";
             }
             else if (unitsConsumed[i] <= 1000)
             {
                  category[i] = "High";
             }
             else
             {
                  category[i] = "Very High";
             }
         }

         // b) Display all consumer details in tabular form
         System.out.println("\n----- Consumer Details -----");
         System.out.printf("%-10s %-15s %-10s %-10s %-12s %-10s%n", "No.", "Name", "Units", "Rate", "Bill Amt", "Category");

         for (int i = 0; i < n; i++)
         {
             System.out.printf("%-10s %-15s %-10.2f %-10.2f %-12.2f %-10s%n",
                     consumerNumber[i], consumerName[i], unitsConsumed[i], ratePerUnit[i], billAmount[i],
     category[i]);
         }

         // c) Total revenue, average units, highest consumption, highest bill
         double totalRevenue = 0;
         double totalUnits = 0;

         for (int i = 0; i < n; i++)
         {
             totalRevenue += billAmount[i];
             totalUnits += unitsConsumed[i];
         }

         double averageUnits = totalUnits / n;

         int highestConsumptionIndex = 0;
         int highestBillIndex = 0;

         for (int i = 1; i < n; i++)
         {
             if (unitsConsumed[i] > unitsConsumed[highestConsumptionIndex])
             {
                 highestConsumptionIndex = i;
             }
             if (billAmount[i] > billAmount[highestBillIndex])
             {
                 highestBillIndex = i;
             }
         }

         System.out.println("\n----- Summary -----");
         System.out.println("Total Revenue: Rs. " + String.format("%.2f", totalRevenue));
         System.out.println("Average Units Consumed: " + String.format("%.2f", averageUnits));
         System.out.println("Highest Consumption: " + consumerName[highestConsumptionIndex] + " (" +
     unitsConsumed[highestConsumptionIndex] + " units)");
         System.out.println("Highest Bill Amount: " + consumerName[highestBillIndex] + " (Rs. " +
     String.format("%.2f", billAmount[highestBillIndex]) + ")");

         // d) Consumers above average consumption, count with bill > 5000
         System.out.println("\n----- Consumers Above Average Consumption (" + String.format("%.2f",
     averageUnits) + " units) -----");

         for (int i = 0; i < n; i++)
         {
             if (unitsConsumed[i] > averageUnits)
             {
                 System.out.println(consumerName[i] + " - " + unitsConsumed[i] + " units");
             }
         }





         int countHighBill = 0;
         for (int i = 0; i < n; i++)
         {
             if (billAmount[i] > 5000)
             {
                 countHighBill++;
             }
         }
         System.out.println("\nNumber of Consumers with Bill > Rs. 5000: " + countHighBill);

         // e) Classification counts
         int lowCount = 0, moderateCount = 0, highCount = 0, veryHighCount = 0;

         for (int i = 0; i < n; i++)
         {
             if (category[i].equals("Low"))
             {
                  lowCount++;
             }
             else if (category[i].equals("Moderate"))
             {
                  moderateCount++;
             }
             else if (category[i].equals("High"))
             {
                  highCount++;
             }
             else
             {
                  veryHighCount++;
             }
         }

         System.out.println("\n----- Consumer Category Distribution -----");
         System.out.println("Low (0-200 units)        : " + lowCount + " consumers");
         System.out.println("Moderate (201-500 units) : " + moderateCount + " consumers");
         System.out.println("High (501-1000 units)    : " + highCount + " consumers");
         System.out.println("Very High (Above 1000)   : " + veryHighCount + " consumers");
     }
 }
