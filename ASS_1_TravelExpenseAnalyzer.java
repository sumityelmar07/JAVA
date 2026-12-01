public class ASS_1_TravelExpenseAnalyzer
 {
     public static void main(String[] args)
     {
         if (args.length < 6)
         {
             System.out.println("Insufficient arguments supplied!");
             System.out.println("java ASS_1_TravelExpenseAnalyzer 'TripID' 'Destination' 'Days' 'TravelExpense' 'AccommodationExpense' 'FoodExpense'");
             return;
         }

         String tripid = args[0];
         String destination = args[1];
         int days = 0;
         double travel_expense = 0, accommo_expense = 0, food_expense = 0;

             days = Integer.parseInt(args[2]);
             travel_expense = Double.parseDouble(args[3]);
             accommo_expense = Double.parseDouble(args[4]);
             food_expense = Double.parseDouble(args[5]);

         System.out.println("Trip ID: "+tripid);
         System.out.println("Destination: "+destination);
         System.out.println("Number of Days: "+days);
         System.out.println("Travel Expense : Rs. " +travel_expense);
         System.out.println("Accommodation Expense: Rs. " +accommo_expense);
         System.out.println("Food Expense : Rs. " +food_expense);

         total_avrage_expe(travel_expense, accommo_expense, food_expense, days);
         highestCategory(travel_expense, accommo_expense, food_expense);
         checkBudget(travel_expense, accommo_expense, food_expense);

     }

     static void total_avrage_expe(double travel_expense, double accommo_expense, double food_expense, int
     no_of_travel_days)
     {
         double t_e = travel_expense + accommo_expense + food_expense;
         double a_epd = t_e / no_of_travel_days;

         System.out.println("Total Expenditure : Rs. " + t_e);
         System.out.println("Average Expense/Day : Rs. " + a_epd);
     }

     static void highestCategory(double travel_expense, double accommo_expense, double food_expense)
     {
         String category;
         double amount;

         if (travel_expense >= accommo_expense && travel_expense >= food_expense)
         {
              category = "Travel";
              amount = travel_expense;
         }
         else if (accommo_expense >= travel_expense && accommo_expense >= food_expense)
         {
              category = "Accommodation";
              amount = accommo_expense;
         }
         else
         {
              category = "Food";
              amount = food_expense;
         }

         System.out.println("Highest Category : " + category + " (Rs. " + amount + ")");




     }

     static void checkBudget(double travel_expense, double accommo_expense, double food_expense)
     {
         double budget = 25000;
         double total = travel_expense + accommo_expense + food_expense;

         if (total <= budget)
         {
              System.out.println("Budget Status: Within Budget");
         }
         else
         {
              System.out.println("Budget Status: Over Budget");
         }
     }
 }
