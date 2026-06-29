package klu;
import java.util.*;
public class Controlstatements {
	public static void main(String args[]) {
		Scanner p=new Scanner(System.in);
		int n=p.nextInt();
		if(n>0) {
			System.out.println("Positive Number");
			
		}
		else if(n<0) {
			System.out.println("Negative Number");
		}
		else {
			System.out.println("Zero");
		}
	
	p.close();
	}
}
