import java.util.Scanner;

  public class Positive{
     public static void main(String [] args) {
     Scanner input = new Scanner(System.in);

     System.out.print("Enter Number: ");
     int num = input.nextInt();

     if(num == 0){
     System.out.println("Zero");
 }

   else if(num > 0){
    if(num % 2 == 0){
    System.out.println("Positive even");
 }

   else{
   System.out.println("Positive odd");
 }

 }

   else{
   if(num % 2 == 0){
    System.out.println("Negative even");
}

   else{
    System.out.println("Negative odd");
}

}
}
}
