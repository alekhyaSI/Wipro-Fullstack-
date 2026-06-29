package klu;
import java.util.Scanner;
public class ControlStatements10 {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int str=p.nextInt();
		if(str==1) {
			System.out.println("January");
			
		}
		else if(str==2) {
			System.out.println("February");
			
		}
		else if(str==3) {
			System.out.println("March");
			
		}
		else if(str==4) {
			System.out.println("April");
			
		}
		else if(str==5) {
			System.out.println("May");
			
		}
		else if(str==6) {
			System.out.println("June");
			
		}
		else if(str==7) {
			System.out.println("July");
			
		}
		else if(str==8) {
			System.out.println("August");
			
		}
		else if(str==9) {
			System.out.println("September");
			
		}
		else if(str==10) {
			System.out.println("October");
			
		}
		else if(str==11) {
			System.out.println("November");
			
		}
		else if(str==12) {
			System.out.println("December");
			
		}
		else  {
			System.out.println("Invalid Month");
			
		}
		p.close();
	}
}

/*
  package klu;

public class ControlStatements10 {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please enter the month in numbers");
            return;
        }

        int month = Integer.parseInt(args[0]);

        switch (month) {
            case 1: System.out.println("January"); break;
            case 2: System.out.println("February"); break;
            case 3: System.out.println("March"); break;
            case 4: System.out.println("April"); break;
            case 5: System.out.println("May"); break;
            case 6: System.out.println("June"); break;
            case 7: System.out.println("July"); break;
            case 8: System.out.println("August"); break;
            case 9: System.out.println("September"); break;
            case 10: System.out.println("October"); break;
            case 11: System.out.println("November"); break;
            case 12: System.out.println("December"); break;
            default:
                System.out.println("Invalid month");
        }
    }
}
*/
 

