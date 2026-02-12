import java.util.*;

class HelloDOS {
   
    static int h1, h2;
    static Scanner hana = new  Scanner (System.in);
    static int Add (int h, int a)
{
  int sum;
  sum = h1 + h2;
  return sum;
}
   public static void main (String aki[]) {
   System.out.println("Welcome to Java!");
   System.out.println("");
   System.out.print("Enter first #: ");
   h1 = hana.nextInt();
   System.out.print("Enter second #: ");
   h2 = hana.nextInt();
   System.out.println("");
   System.out.println("Sum: " + Add(h1,h2));

}
}
