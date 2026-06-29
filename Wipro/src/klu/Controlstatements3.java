package klu;

import java.util.Scanner;

public class Controlstatements3 {
	public static void main(String args[]) {
		Scanner p=new Scanner(System.in);
		int n=p.nextInt();
		if(n%2==0) {
			System.out.println("Even Number");
			
		}
		else  {
			System.out.println("Odd Number");
		}
		
	
	p.close();
}
}
