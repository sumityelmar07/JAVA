import java.io.BufferedReader;
 import java.io.FileReader;

 /**
   * ASS_1_SourceCodeAnalyzer reads a Java source file and generates
   * a statistics report about its contents.
   *
   * @author Your Name
   * @version 1.0
   */
 public class ASS_1_SourceCodeAnalyzer
 {
      /**
        * Checks whether a line is blank (empty or only whitespace).
        * @param line the line to check
        * @return true if the line is blank
        */
      static boolean isBlank(String line)
      {
           return line.trim().isEmpty();
      }

     /**
      * Checks whether a line is a comment line.
      * @param line the line to check
      * @return true if the line is a comment
      */
     static boolean isComment(String line)




     {
         String trimmed = line.trim();
         return trimmed.startsWith("//") || trimmed.startsWith("/*") || trimmed.startsWith("*");
     }

     /**
       * Counts occurrences of a keyword in a line, matching whole words only.
       * @param line the line to search
       * @param keyword the keyword to count
       * @return number of occurrences
       */
     static int countKeywordOccurrences(String line, String keyword)
     {
          String[] tokens = line.split("[^a-zA-Z0-9_]+");
          int count = 0;

         for (int i = 0; i < tokens.length; i++)
         {
             if (tokens[i].equals(keyword))
             {
                 count++;
             }
         }

         return count;
     }

     /**
       * Main method - entry point of the program.
       * @param args command-line arguments; args[0] should be the source file name
       */
     public static void main(String[] args)
     {
          if (args.length < 1)
          {
              System.out.println("Please provide a Java source file name as a command-line argument.");
              return;
          }

         String fileName = args[0];

         int totalLines = 0;
         int blankLines = 0;
         int commentLines = 0;
         int nonCommentLines = 0;
         int systemOutLines = 0;

         int classCount = 0;
         int publicCount = 0;
         int privateCount = 0;
         int staticCount = 0;
         int ifCount = 0;
         int elseCount = 0;
         int forCount = 0;
         int whileCount = 0;
         int switchCount = 0;

         int stringLiteralCount = 0;
         int classDeclarationCount = 0;
         int methodDeclarationCount = 0;
         int totalWords = 0;

         String longestLine = "";
         int longestLineLength = 0;

         StringBuilder report = new StringBuilder();

         try
         {
               BufferedReader br = new BufferedReader(new FileReader(fileName));
               String line;

               while ((line = br.readLine()) != null)
               {
                   totalLines++;
                   if (isBlank(line))





                  {
                       blankLines++;
                  }
                  else if (isComment(line))
                  {
                       commentLines++;
                  }
                  else
                  {
                       nonCommentLines++;
                  }

                  if (line.contains("System.out"))
                  {
                      systemOutLines++;
                  }

                  classCount += countKeywordOccurrences(line, "class");
                  publicCount += countKeywordOccurrences(line, "public");
                  privateCount += countKeywordOccurrences(line, "private");
                  staticCount += countKeywordOccurrences(line, "static");
                  ifCount += countKeywordOccurrences(line, "if");
                  elseCount += countKeywordOccurrences(line, "else");
                  forCount += countKeywordOccurrences(line, "for");
                  whileCount += countKeywordOccurrences(line, "while");
                  switchCount += countKeywordOccurrences(line, "switch");

                  // Count string literals (very simple: count quote pairs)
                  int quoteCount = 0;
                  for (int i = 0; i < line.length(); i++)
                  {
                      if (line.charAt(i) == '"')
                      {
                          quoteCount++;
                      }
                  }
                  stringLiteralCount += quoteCount / 2;

                  // Class declarations
                  if (line.contains("class ") && !isComment(line))
                  {
                      classDeclarationCount++;
                  }

                 // Method declarations (simple heuristic: contains "(" and ")" and "{" but not
     "if/for/while/switch" and not a class line)
                 String trimmedLine = line.trim();
                 if (trimmedLine.contains("(") && trimmedLine.contains(")") &&
                     !trimmedLine.startsWith("if") && !trimmedLine.startsWith("for") &&
                     !trimmedLine.startsWith("while") && !trimmedLine.startsWith("switch") &&
                     !trimmedLine.contains("class ") && !isComment(line) &&
                     (trimmedLine.contains("void") || trimmedLine.contains("static") ||
                      trimmedLine.contains("public") || trimmedLine.contains("private")))
                 {
                     methodDeclarationCount++;
                 }

                  // Word count
                  if (!isBlank(line))
                  {
                      String[] words = line.trim().split("\\s+");
                      totalWords += words.length;
                  }

                  // Longest line
                  if (line.length() > longestLineLength)
                  {
                      longestLineLength = line.length();
                      longestLine = line;
                  }
             }

             br.close();

             // Build report using StringBuilder
             report.append("========================================\n");





             report.append("       SOURCE CODE ANALYSIS REPORT       \n");
             report.append("========================================\n");
             report.append("File Analyzed         : ").append(fileName).append("\n");
             report.append("----------------------------------------\n");
             report.append("Total Lines           : ").append(totalLines).append("\n");
             report.append("Blank Lines           : ").append(blankLines).append("\n");
             report.append("Comment Lines         : ").append(commentLines).append("\n");
             report.append("Non-Comment Lines     : ").append(nonCommentLines).append("\n");
             report.append("Lines with System.out : ").append(systemOutLines).append("\n");
             report.append("----------------------------------------\n");
             report.append("Keyword Occurrences:\n");
             report.append(" class    : ").append(classCount).append("\n");
             report.append(" public : ").append(publicCount).append("\n");
             report.append(" private : ").append(privateCount).append("\n");
             report.append(" static : ").append(staticCount).append("\n");
             report.append(" if       : ").append(ifCount).append("\n");
             report.append(" else     : ").append(elseCount).append("\n");
             report.append(" for      : ").append(forCount).append("\n");
             report.append(" while    : ").append(whileCount).append("\n");
             report.append(" switch : ").append(switchCount).append("\n");
             report.append("----------------------------------------\n");
             report.append("String Literals       : ").append(stringLiteralCount).append("\n");
             report.append("Class Declarations    : ").append(classDeclarationCount).append("\n");
             report.append("Method Declarations   : ").append(methodDeclarationCount).append("\n");
             report.append("Total Words           : ").append(totalWords).append("\n");
             report.append("----------------------------------------\n");
             report.append("Longest Line Length   : ").append(longestLineLength).append("\n");
             report.append("Longest Line          : ").append(longestLine).append("\n");
             report.append("========================================\n");

             System.out.println(report);

         }
         catch (Exception e)
         {
             System.out.println("Error reading file: " + e.getMessage());
         }
     }
 }
