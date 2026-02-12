import java.util.*;

class MathOper2 {
static Scanner hana = new Scanner(System.in);
public static void main (String[]Hans) {

 int N1 = 0;
 int N2 = 0;

System.out.print("Enter first number: ");
N1 = hana.nextInt();
System.out.print("Enter second number: ");
N2 = hana.nextInt();

 System.out.println("Sum = " + Sum(N1, N2));
 System.out.println("Difference = " + Diff(N1, N2));
 System.out.println("Product = " + Prod(N1, N2));
 System.out.println("Quotient = " + Quot(N1, N2));
 System.out.println("Remainder = " + Rem (N1, N2));
}

static int Sum (int x, int y) {return x + y; }
static int Diff (int x, int y) {return x - y; }
static int  Prod (int x, int y) {return x * y; }
static int Quot (int x, int y) {return x / y; }
static int Rem (int x, int y) {return x % y; }
}
