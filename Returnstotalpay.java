import java.util.Scanner;
   public class Returnstotalpay{
     public static void main(String [] args) {

     Scanner scanner = new Scanner(System.in);

     System.out.print("Enter Number Of Hours Worked: ");
     double hours =  scanner.nextDouble();

    System.out.print("Enter Hourly Rate: ");
     double rate =  scanner.nextDouble();

    double pay;


    if(hours <= 40){
    pay = hours * rate;
   }
   else{
   double overtimehours = hours - 40;
   pay = (40 * rate) +(overtimehours * rate * 1.5);
}
   System.out.println("The tatal pay is " + pay);

  }
}