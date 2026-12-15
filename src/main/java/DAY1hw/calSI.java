package DAY1hw;

import java.util.Scanner;

public class calSI {

	public calSI() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Calculate Simple Intrest:\n");
	        System.out.println("Principal=");
	        int p = sc.nextInt();
	        System.out.println("Time Period=");
	        float n =sc.nextFloat();
	        System.out.println("Rate of Intrest=");
	        float r =sc.nextFloat();
	        float SI= (p*n*r)/100;
	        System.out.println(" Simple Intrest="+SI);
	}

}
