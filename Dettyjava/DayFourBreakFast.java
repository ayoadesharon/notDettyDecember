public class sumOfNumSolved{
public static void main(String[]args){

int sum = 0;
for (int number=1;number <= 100;number ++){

	sum = sum + number;
if( number % 5 == 0){
  System.out.println(number);
}

}
System.out.println("Sum of 1 to 100:" + sum);

	}
}
