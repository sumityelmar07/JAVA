import java.util.*;
 public class ASS_1_StringFrequency
 {
     int totalnowords = 0;
     int alpha = 0;
     int vowels =0;
     int consonants =0;
     int digits=0;
     int spaces=0;
     int special_characters=0;

     int[] vowelfreq = new int[5];
     int[] charfreq = new int[26];
     void countwords (String str)
     {
         String[] words = str.split("\\s+");
         //totalnowords = words.length;
         for (int i = 0; i < words.length; i++)
         {
             if (words[i].matches(".*[a-zA-Z].*"))
             {
             totalnowords++;
             }
         }
     }
     void countChar(String str)
     {
         for (int i=0;i<str.length();i++)
         {
             char ch = str.charAt(i);
             char loweCh = Character.toLowerCase(ch);
             if(Character.isLetter(ch))
             {
                  alpha++;
                  charfreq[loweCh - 'a']++;
                  if(loweCh=='a' || loweCh=='e' || loweCh=='i' || loweCh=='o' || loweCh=='u')
                  {
                       vowels++;
                       if(loweCh=='a')
                       {
                           vowelfreq[0]++;
                       }
                       else if(loweCh=='e')
                       {
                           vowelfreq[1]++;
                       }
                       else if(loweCh=='i')
                       {
                           vowelfreq[2]++;
                       }
                       else if(loweCh=='o')
                       {
                           vowelfreq[3]++;
                       }
                       else if(loweCh=='u')
                       {
                           vowelfreq[4]++;
                       }
                  }
                  else
                  {
                       consonants++;
                  }
             }
             else if (Character.isDigit(ch))
             {
                  digits++;
             }
             else if (ch == ' ')
             {
                  spaces++;
             }
             else




             {
                  special_characters++;
             }
         }
     }

     void displayCharFreq()
     {
         int maxIndex = 0;
         for(int i =1;i<26;i++)
         {
             if(charfreq[i]>charfreq[maxIndex])
             {
                 maxIndex = i;
             }
         }
         char mostFrequentChar = (char) ('a' + maxIndex);
         System.out.println("Most frequent character: " + (char)(maxIndex + 'a') + " with frequency: " +
     charfreq[maxIndex]);
     }

     static String convertVowelsToUpperCase(String str)
     {
         StringBuilder result = new StringBuilder();

         for (int i = 0; i < str.length(); i++)
         {
             char ch = str.charAt(i);
             char lowerCh = Character.toLowerCase(ch);

             if (lowerCh == 'a' || lowerCh == 'e' || lowerCh == 'i' || lowerCh == 'o' || lowerCh == 'u')
             {
                  result.append(Character.toUpperCase(ch));
             }
             else
             {
                  result.append(ch);
             }
         }

         return result.toString();
     }
     void displayCounts()
     {
         System.out.println("Total number of words: " + totalnowords);
         System.out.println("Total number of alphabets: " + alpha);
         System.out.println("Total number of vowels: " + vowels);
         System.out.println("Total number of consonants: " + consonants);
         System.out.println("Total number of digits: " + digits);
         System.out.println("Total number of spaces: " + spaces);
         System.out.println("Total number of special characters: " + special_characters);
     }

     void displyvowelfreq()
     {
         System.out.println("Frequency of vowels:");
         System.out.println("a :"+ vowelfreq[0]);
         System.out.println("e :"+ vowelfreq[1]);
         System.out.println("i :"+ vowelfreq[2]);
         System.out.println("o :"+ vowelfreq[3]);
         System.out.println("u :"+ vowelfreq[4]);
     }


     public static void main(String[] args)
     {
         Scanner sc = new Scanner (System.in);
         System.out.println("Enter a string");
         String str = sc.nextLine();
         str = str.trim();

         ASS_1_StringFrequency obj = new ASS_1_StringFrequency();
         obj.countwords(str);
         obj.countChar(str);
         obj.displayCounts();
         obj.displyvowelfreq();





         obj.displayCharFreq();

         String modifiedString = convertVowelsToUpperCase(str);
         System.out.println("Modified string with vowels in uppercase: " + modifiedString);
     }
 }
