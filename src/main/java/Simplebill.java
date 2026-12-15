import java.util.Scanner;

public class Simplebill {

	public Simplebill() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Item price=");
		double itemPrice = sc.nextDouble();
		System.out.println("Quantity=");
        int quantity = sc.nextInt();
        System.out.println("TaxRate=");
        double taxRate = sc.nextDouble();

        double subtotal = itemPrice * quantity;
        double taxAmount = subtotal * taxRate;
        double finalBill = subtotal + taxAmount;

        System.out.println("Subtotal = " + subtotal);
        System.out.println("Tax = " + taxAmount);
        System.out.println("Final bill = " + finalBill);
	}

}
