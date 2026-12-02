import java.util.Scanner;
public class BackToSender{
public static void main(String[]args){

Scanner input=new Scanner(System.in);
System.out.println("Enter delivery:");
int deliveryCompleted= input.nextInt();

int result = logisticsCalculator(deliveryCompleted);
System.out.println(result);

  }
  
  public static int logisticsCalculator(int delivery) {
  
  int total = 0;
  
 if (delivery > 100){

System.out.println("Invalid input");
System.exit(0);
} 
  
else if (delivery > 0 && delivery < 50){

total+= delivery*160 + 5000;
System.out.println(total);
}
else if ( delivery>=50 && delivery<=59){
total= delivery*200 + 5000;
}

else if ( delivery>=60 && delivery<=69){
total= delivery*250 + 5000;
}
else if ( delivery>=70){
total= delivery*500 + 5000;
}

return total;

}

}
