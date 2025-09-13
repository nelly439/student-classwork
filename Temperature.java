import java.util.Scanner;
  public class Temperature{
    public static void main(String [] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter temperature in celcius: ");
    int num = input.nextInt();

    if(num < 0){
    System.out.print("Freezing");
}

   else if(num > 0 && num <= 15){
   System.out.print("Cold");
}

  else if(num > 16 && num <= 25){
   System.out.print("Warm");
}

  else{
   System.out.print("Hot");
}

}
} 