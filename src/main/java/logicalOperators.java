
public class logicalOperators {

	public logicalOperators() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  boolean hasRegistration = true;
	        boolean hasPaidFees = true;

	        boolean canAttendExam = hasRegistration && hasPaidFees;

	        System.out.println("Can attend exam = " + canAttendExam);
	}

}
