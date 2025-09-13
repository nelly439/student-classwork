import java.util.Scanner;

  public class Squarenumbers{
  public static void main(String [] args){

  Scanner input = new Scanner(System.in);

   System.out.print("Enter number: ");
   int num = input.nextInt();

  int square = 0;
  for(int count = 0; count < num ; count++){
    square = num + square;
}
System.out.print(square);

}
}