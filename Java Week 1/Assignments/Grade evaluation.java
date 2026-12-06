import java.util.Scanner;
public class grade{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter your marks ");
    int m = sc.nextInt();
        if (m < 0 || m > 100) {
            System.out.println("Invalid Marks!");
        }
        else if (m >= 80) {
            System.out.println("Grade: A");
        }
        else if (m >= 60) {
            System.out.println("Grade: B");
        }
        else if (m >= 40) {
            System.out.println("Grade: C");
        }
        else {
            System.out.println("Grade: Fail");
        }
        sc.close();
  }
}