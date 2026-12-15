
public class typeconversion {

	public typeconversion() {
		// TODO Auto-generated constructor stub
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int wholeNumber = 45;
        double widenedValue = wholeNumber;
        double decimalNumber = 78.95;
        int narrowedValue = (int) decimalNumber;
        System.out.println("Widened value = " + widenedValue);
        System.out.println("Narrowed value = " + narrowedValue); 
   	}

}
