package DAY1hw;

import java.util.Scanner;

public class ArithmaticOperators {

	public ArithmaticOperators() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st number=");
		float a =sc.nextFloat();
		System.out.println("Enter 2nd number=");
		float b =sc.nextFloat();
	        System.out.println("Add = " + (a + b)); 
	        System.out.println("Subtract = " + (a - b)); 
	        System.out.println("Multiply = " + (a * b)); 
	        System.out.println("Divide = " + (a / b)); 
	        System.out.println("Remainder = " + (a % b)); 
	}

}
