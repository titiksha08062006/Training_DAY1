package DAY1hw;

import java.util.Scanner;

public class stdmarks {

	public stdmarks() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Roll no.:");   
		int roll=sc.nextInt();   
        System.out.print("Enter Marks of 6 Subjcts: \n");
        System.out.print("Enter Marks of Subjct1= ");
        int sub1= sc.nextInt();
        System.out.print("Enter Marks of Subjct2= ");
        int sub2= sc.nextInt();
        System.out.print("Enter Marks of Subjct3= ");
        int sub3= sc.nextInt();
        System.out.print("Enter Marks of Subjct4= ");
         int  sub4= sc.nextInt();
        System.out.print("Enter Marks of Subjct5= ");
        int sub5= sc.nextInt();
        System.out.print("Enter Marks of Subjct6= ");
        int sub6= sc.nextInt();
                float result= sub1+sub2+sub3+sub4+sub5+sub6;
        System.out.print("RESULT ="+result+"/600" );
        float per = (result/500)*100;
        System.out.print("\n Percentage ="+per+"/100" );

	}

}
