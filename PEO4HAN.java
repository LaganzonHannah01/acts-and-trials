/* Hannah Christinna D. Laganzon (BSIT1DG1)
This is a java program that will accept three integer numbers (name N1, N2, and N3) and display the highest among the three.
*/

import java.util.Scanner;

public class PEO2HAN {
  public static void main (String [] Han) {
   Scanner hana = new Scanner (System.in);
   int N1, N2, N3;
   System.out.print("Enter your first integer: ");
   N1 = hana.nextInt();
   System.out.print("Enter your second integer: ");
   N2 = hana.nextInt();
   System.out.print("Enter your third integer: ");
   N3 = hana.nextInt();
 
   if (N1>N2 && N1>N3){
   System.out.println("The highest integer is "+ N1);
   }
  else if (N2>N1 && N2>N3){
  System.out.println("The highest integer is "+ N2);
   }  
  else 
  System.out.println("The highest integer is "+ N3);
  }
 }

