import java.util.Scanner;
  public class Multiple{
     public static void main(String[] args){
     Scanner input = new Scanner(System.in);

     System.out.print("Enter an integer: ");
     int num = input.nextInt();

     int remainder = 0;

     if(num % 6 == 0 || num % 7 == 0) {
     System.out.println("This number is a multiple of " + num);

}

     else {
     System.out.println("This number is not a multiple of " + num);

}

}
}