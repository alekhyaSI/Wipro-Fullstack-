package klu;



public class ControlStatements7 {
public static void main(String args[]) {
	
	String str = args[0];
	int age = Integer.parseInt(args[1]);
	
	if (str.equals("Female")) {
		if(age>=1 && age<=58) {
			System.out.println("percentage of interest is 8.2%");
		
		}
		else if(age>=59 && age<=100) {
			System.out.println("percentage of interest is 9.2%");
		}
	}
	else if (str.equals("Male")) {
		if(age>=1 && age<=58) {
			System.out.println("percentage of interest is 8.4%");
		
		}
		else if(age>=59 && age<=100) {
			System.out.println("percentage of interest is 10.5%");
		}
	}
	
}
}
