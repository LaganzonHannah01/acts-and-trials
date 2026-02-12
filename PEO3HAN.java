/* Hannah Christinna D. Laganzon (BSIT1DG1)
This is a java program that will accept two integer numbers (name N1 and N2) and display if N1 is greater than, less than or equal to N2.  
*/

import java.util.Scanner;

public class PEO2HAN {
  public static void main (String [] Han) {
   Scanner hana = new Scanner (System.in);
   int N1, N2;
   System.out.print("Enter your first integer: ");
   N1 = hana.nextInt();
   System.out.print("Enter your second integer: ");
   N2 = hana.nextInt();
 
   if (N1>N2){
   System.out.println("Your first integer is greater than your second integer.");
   }
  else if (N2>N1){
  System.out.println("Your second integer is greater than your first integer.");
   }  
  else 
  System.out.println("Your first and second integers are equal");
  }
 }

