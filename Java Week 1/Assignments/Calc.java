
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      // taking inputs

      System.out.println("Calculator");
      System.out.println("1.Addition");
      System.out.println("2.Subtraction");
      System.out.println("3.Multiplication");
      System.out.println("4.Division");
      System.out.println("Enter Your Choice : ");
      int ch = sc.nextInt();
      System.out.println("Enter the first number : ");
      double n1 = sc.nextInt();
      System.out.println("Enter the second number : ");
      double n2 = sc.nextInt();

      //calculatior functionalities
      switch(ch){
        case 1:
          System.out.println("Result = " + (n1+n2));
          break;
        case 2:
          System.out.println("Result = " + (n1-n2));
          break;
        case 3:
          System.out.println("Result = " + (n1*n2));
          break;
        case 4:
          if(n2==0)
            System.out.println("Division by zero is not valid");
          else
            System.out.println("Result = " + (n1/n2));
          break;
      }
      sc.close();

    }
}
