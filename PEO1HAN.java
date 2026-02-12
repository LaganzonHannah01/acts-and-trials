/* Hannah Christinna D. Laganzon (BSIT1DG1)
Write a java program that will accept an integer number and display if the number is Odd or Even.
*/

import java.util.Scanner;

public class PEO1HAN {
  public static void main (String [] Han) {
   Scanner hana = new Scanner (System.in);
   int integer;
   System.out.print("Enter an integer: ");
   integer = hana.nextInt();
 
   if (integer%2==0){
   System.out.println("Even");
  }
  else {
  System.out.println("Odd");
   }  
  }
 }


