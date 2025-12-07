package myjava;
import java.util.Scanner;
public class Bhuvi {
public static void main(String[] args) {
	Scanner b=new Scanner(System.in);
	 
 System.out.print("enter the mark=");
	 int number = b.nextInt();
	 
	 
	 if (number >= 91 && number <= 100) {
		 System.out.println("A grade ");
	 }
	 else if (number >= 81 && number <= 90) {
		 System.out.println("B grade ");
	 }
	 else if (number >= 71 && number <= 80) {
		 System.out.println("C grade ");
	 }
	 else if (number >= 61 && number <= 70) {
		 System.out.println("B grade ");
	 }
	 else {
		 System.out.println("FAIL ");
	 }


}}
