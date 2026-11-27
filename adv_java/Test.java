import java.util.Scanner;

public class Test{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Enter Two Numbers: ");
    int a = input.nextInt();
    int b = input.nextInt();
    int sum = a + b;
    System.out.println("Sum of " + a + " and " + b + " is: " + sum);
    input.close();
  }
}
