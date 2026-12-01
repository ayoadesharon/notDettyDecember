import java.util.Scanner;
public class UpperCase{
public static void main(String[]args){

Scanner input = new Scanner (System.in);
System.out.print ("Enter your letter:");
String letter =input.nextLine();

String result= letter.toUpperCase();
System.out.println(result);
  
  }
}
