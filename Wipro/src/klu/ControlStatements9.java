package klu;
import java.util.Scanner;
public class ControlStatements9 {
public static void main(String[] args) {
	Scanner p=new Scanner(System.in);
	char str=p.next().charAt(0);
	if(str=='R') {
		System.out.println("Red");
		
	}
	else if(str=='B') {
		System.out.println("Blue");
		
	}
	else if(str=='G') {
		System.out.println("Green");
		
	}
	else if(str=='O') {
		System.out.println("Orange");
		
	}
	else if(str=='Y') {
		System.out.println("Yellow");
		
	}
	else if(str=='W') {
		System.out.println("White");
		
	}
	else  {
		System.out.println("Invalid Code");
		
	}
	p.close();
}
}
