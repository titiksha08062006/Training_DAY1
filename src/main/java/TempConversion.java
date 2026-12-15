import java.util.Scanner;

public class TempConversion {

	public TempConversion() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER THE TEMPERATURE IN CELCIOUS:");
		double C= sc.nextDouble();
		double 	F=(C*9/5)+32;
		System.out.println("\nTEMPERATURE CONVERT INTO FERANATE:"+F);
	
	}

}
