package DAY1hw;

import java.util.Scanner;

public class CompareAges {

	public CompareAges() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
	        System.out.print("Enter Age 1: ");
	        int age1 = sc.nextInt();
	        System.out.print("Enter Age 2: ");
	        int age2 = sc.nextInt();

	        System.out.println("Equal (==) = " + (age1 == age2));
	        System.out.println("Not Equal (!=) = " + (age1 != age2));
	        System.out.println("Greater (>) = " + (age1 > age2));
	        System.out.println("Less (<) = " + (age1 < age2));
	        System.out.println("Greater/Equal (>=) = " + (age1 >= age2));
	        System.out.println("Less/Equal (<=) = " + (age1 <= age2));
	}

}
