import java.util.Scanner;

public class RectangleCal {

	public RectangleCal() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("Rectangle Calculation:");
        System.out.print("Enter length: ");
        float l= sc.nextInt();
        System.out.print("Enter breath number: ");
        float b = sc.nextInt();
        System.out.print("Area of Rectangle= " + (l*b));
        System.out.print("\n Perimeter of Rectangle= " + 2*(l*b));
        
	}

}
