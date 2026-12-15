package DAY1hw;

import java.util.Scanner;

public class KmTom {

	public KmTom() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter Kilometres: ");
	        double km = sc.nextDouble();

	        System.out.println("Metres = " + (km * 1000));
	        System.out.println("Centimetres = " + (km * 100000));
	       
	}

}
