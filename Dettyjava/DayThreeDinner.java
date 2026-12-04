public class DayThreeDinner{
public static void main(String[]args){

int number1=1;
int number2=1;

while(number1<=100){
  System.out.print(number1 + " ");
  int total = number1 + number2;
  number1=number2;
  number2=total;
}

}

}
