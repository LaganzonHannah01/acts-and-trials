class DecisionDemo {
 public static void main (String args[])
{
   Scanner input = new Scanner (System.in);
   double grad;
   grad = input.nextDouble();

   if (grad > 75)
    System.out.print("You passed! Congratulations!");
   else 
    System.out.println("You failed. See you Summer.");
  
  if (grad > 89)
     System.out.println("Excellent. Nice job!");
  else if (grad > 79)
     System.out.println("Very good!");
  else if (grad > 74)
     System.out.println("Good.");
  else 
     System.out.println("Poor performance.");

int day = 7;
  switch (day) {
case 1:System.out.print("Sunday"); break;
case 2:System.out.print("Monday"); break;
case 3:System.out.print("Tuesday"); break;
case 4:System.out.print("Wednesday"); break;
case 5:System.out.print("Thursday"); break;
case 6:System.out.print("Friday"); break;
case 7:System.out.print("Saturday"); break;

}
 }
  }


/*
Grades
100 - 90 
89  - 80
79  - 75
74 below
*/
