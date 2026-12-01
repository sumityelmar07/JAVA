import java.io.BufferedReader;
 import java.io.IOException;
 import java.io.InputStreamReader;

 public class ASS_1_MiniTextEditor
 {
     // Count number of words
     int countWords(String str)
     {
         String trimmed = str.trim();

         if (trimmed.isEmpty())
         {
             return 0;
         }

         String[] words = trimmed.split("\\s+");

         return words.length;
     }

     // Convert text to uppercase
     void toUpperCase(StringBuilder sb)
     {
         String text = sb.toString().toUpperCase();
         sb.setLength(0);
         sb.append(text);
     }

     // Convert text to lowercase
     void toLowerCase(StringBuilder sb)
     {
         String text = sb.toString().toLowerCase();




         sb.setLength(0);
         sb.append(text);
     }

     // Reverse text
     void reverseText(StringBuilder sb)
     {
         sb.reverse();
     }

     // Replace a word
     void replaceWord(
             StringBuilder sb,
             String oldWord,
             String newWord)
     {
         String[] words = sb.toString().split("\\s+");

         StringBuilder result = new StringBuilder();

         for (int i = 0; i < words.length; i++)
         {
             if (words[i].equals(oldWord))
             {
                  result.append(newWord);
             }
             else
             {
                  result.append(words[i]);
             }

             if (i < words.length - 1)
             {
                 result.append(" ");
             }
         }

         sb.setLength(0);
         sb.append(result);
     }

     // Delete a word
     void deleteWord(
             StringBuilder sb,
             String wordToDelete)
     {
         String[] words = sb.toString().split("\\s+");

         StringBuilder result = new StringBuilder();

         for (int i = 0; i < words.length; i++)
         {
             if (!words[i].equals(wordToDelete))
             {
                 if (result.length() > 0)
                 {
                     result.append(" ");
                 }

                  result.append(words[i]);
             }
         }

         sb.setLength(0);
         sb.append(result);
     }

     // Insert a word at a word position
     void insertWordAtPosition(
             StringBuilder sb,
             String word,
             int position)
     {
         String text = sb.toString().trim();

         String[] words;





         if (text.isEmpty())
         {
              words = new String[0];
         }
         else
         {
              words = text.split("\\s+");
         }

         if (position < 0 || position > words.length)
         {
             System.out.println("Invalid position!");
             return;
         }

         StringBuilder result = new StringBuilder();

         for (int i = 0; i < words.length; i++)
         {
             if (i == position)
             {
                 result.append(word);
                 result.append(" ");
             }

             result.append(words[i]);

             if (i < words.length - 1)
             {
                 result.append(" ");
             }
         }

         // Insert at the end
         if (position == words.length)
         {
             if (result.length() > 0)
             {
                 result.append(" ");
             }

             result.append(word);
         }

         sb.setLength(0);
         sb.append(result);
     }

     // Count occurrences of a word
     int countOccurrences(
             StringBuilder sb,
             String word)
     {
         String[] words = sb.toString().split("\\s+");

         int count = 0;

         for (int i = 0; i < words.length; i++)
         {
             if (words[i].equals(word))
             {
                 count++;
             }
         }

         return count;
     }

     // Display menu
     void displayMenu()
     {
         System.out.println();
         System.out.println("===== Mini Text Editor =====");
         System.out.println("1. Convert to Uppercase");
         System.out.println("2. Convert to Lowercase");
         System.out.println("3. Reverse Text");





         System.out.println("4. Replace a Word");
         System.out.println("5. Delete a Word");
         System.out.println("6. Insert Word at Position");
         System.out.println("7. Count Occurrences of a Word");
         System.out.println("8. Display Original, Modified Text and Word Counts");
         System.out.println("9. Exit");
     }

     public static void main(String[] args) throws IOException
     {
         BufferedReader br =
             new BufferedReader(
                 new InputStreamReader(System.in)
             );

         // Create object
         ASS_1_MiniTextEditor obj = new ASS_1_MiniTextEditor();

         // Accept paragraph using BufferedReader
         System.out.println("Enter a paragraph:");

         String originalText = br.readLine();

         // Create StringBuilder for modification
         StringBuilder sb = new StringBuilder(originalText);

         // Store original word count
         int originalWordCount = obj.countWords(originalText);

         int choice;

         do
         {
              obj.displayMenu();

              System.out.print("Enter your choice: ");
              choice = Integer.parseInt(br.readLine());

              switch (choice)
              {
                  case 1:

                       obj.toUpperCase(sb);

                       System.out.println(
                           "Uppercase: " + sb
                       );

                       break;

                  case 2:

                       obj.toLowerCase(sb);

                       System.out.println(
                           "Lowercase: " + sb
                       );

                       break;

                  case 3:

                       obj.reverseText(sb);

                       System.out.println(
                           "Reversed: " + sb
                       );

                       break;

                  case 4:

                       System.out.print(
                           "Enter word to replace: "
                       );
                       String oldWord = br.readLine();





                      System.out.print(
                          "Enter new word: "
                      );

                      String newWord = br.readLine();

                      obj.replaceWord(
                          sb,
                          oldWord,
                          newWord
                      );

                      System.out.println(
                          "Updated Text: " + sb
                      );

                      break;

                  case 5:

                      System.out.print(
                          "Enter word to delete: "
                      );

                      String deleteWord = br.readLine();

                      obj.deleteWord(
                          sb,
                          deleteWord
                      );

                      System.out.println(
                          "Updated Text: " + sb
                      );

                      break;

                  case 6:

                      System.out.print(
                          "Enter word to insert: "
                      );

                      String insertWord = br.readLine();

                      System.out.print(
                          "Enter position (0-based): "
                      );

                      int position =
                          Integer.parseInt(
                              br.readLine()
                          );

                      obj.insertWordAtPosition(
                          sb,
                          insertWord,
                          position
                      );

                      System.out.println(
                          "Updated Text: " + sb
                      );

                      break;

                  case 7:

                      System.out.print(
                          "Enter word to count: "
                      );

                      String searchWord = br.readLine();

                      int count =
                          obj.countOccurrences(





                                 sb,
                                 searchWord
                            );

                       System.out.println(
                           "\"" + searchWord +
                           "\" occurs " + count +
                           " times"
                       );

                       break;

                  case 8:

                       int modifiedWordCount =
                           obj.countWords(
                               sb.toString()
                           );

                       System.out.println();
                       System.out.println(
                           "----- Text Summary -----"
                       );

                       System.out.println(
                           "Original Text : " +
                           originalText
                       );

                       System.out.println(
                           "Modified Text : " +
                           sb
                       );

                       System.out.println(
                           "Words Before : " +
                           originalWordCount
                       );

                       System.out.println(
                           "Words After    : " +
                           modifiedWordCount
                       );

                       break;

                  case 9:

                       System.out.println(
                           "Exiting Mini Text Editor..."
                       );

                       break;

                  default:

                       System.out.println(
                           "Invalid choice!"
                       );
             }

         } while (choice != 9);

         br.close();
     }
 }
