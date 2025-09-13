import java.util.Scanner;

public class Userinteger{
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter a whole number: ");
    int userIntegerInput = scanner.nextInt();

    if(userIntegerInput % 3 == 0 && userIntegerInput % 5 == 0) {
      System.out.println("Divisible by both");
    } else if(userIntegerInput % 5 == 0) {
      System.out.println("Divisible by 5");
    } else if(userIntegerInput % 3 == 0) {
      System.out.println("Divisible by 3");
    } else {
      System.out.println("Not divisible");
    }
  }
}