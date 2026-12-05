import java.util.Scanner;
public class DayTwoLunch2{
public static void main(String[]args){

Scanner input= new Scanner (System.in);
System.out.print("Enter number:");
int number= input.nextInt();

int count=0;

for (int factor = 1; factor <= number ; factor++){

  if (number% factor == 0){
  count++;

}

if(count == 2){
System.out.println("it is a prime number");
}
else{
  System.out.println("it is not a prime number");
}
}
}
