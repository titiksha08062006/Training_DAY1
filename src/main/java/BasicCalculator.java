import java.util.Scanner;

public class BasicCalculator {

	public BasicCalculator() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   Scanner sc = new Scanner(System.in);

	        System.out.println("Basic Calculator");
	        System.out.print("Enter first number: ");
	        int num1 = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int num2 = sc.nextInt();
	        System.out.print("Sum of two numbers= " + (num1+num2));
	        System.out.print("\nDifference of two numbers= " +( num1-num2));
	        System.out.print("\nProduct of two numbers= " + (num1*num2));
	        System.out.print("\nQuotient of two numbers= " +( num1/num2));
	        System.out.print("\n Remainder of two numbers= " + (num1%num2));

	}

}
