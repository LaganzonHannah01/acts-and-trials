/* Hannah Christinna D. Laganzon (BSIT1DG1)
This is a java program that will accept an integer number and display if the number is Positive/Negative/Zero
*/

import java.util.Scanner;

public class PEO2HAN {
  public static void main (String [] Han) {
   Scanner hana = new Scanner (System.in);
   int integer;
   System.out.print("Enter an integer: ");
   integer = hana.nextInt();
 
   if (integer>0){
   System.out.println("Positive");
   }
  else if (integer<0){
  System.out.println("Negative");
   }  
  else 
  System.out.println("Zero");
  }
 }

