import java.util.Scanner;

public class comparison {

	public comparison() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the first number:");
		 int first= sc. nextInt();
		 System.out.println("Enter the second number:");
		 int second= sc. nextInt();
	        System.out.println("Equal = " + (first == second));
	        System.out.println("Not equal = " + (first != second));
	        System.out.println("Greater = " + (first > second));
	        System.out.println("Less = " + (first < second));
	        System.out.println("Greater/equal = " + (first >= second));
	        System.out.println("Less/equal = " + (first <= second));
	}

}
