package klu;
import java.util.Scanner;
public class ControlStatements18 {
public static void main(String[] args) {
	Scanner p=new Scanner(System.in);
	int n=p.nextInt();
	int ori=n;
	int rev=0;
	while(n>0) {
		int rem=n%10;
		rev=rev*10+rem;
		n=n/10;
	}
	if(ori==rev)
	System.out.println("Palindrom number");
	else
System.out.println("Not a Palindrom number");
	p.close();
	
}
}
