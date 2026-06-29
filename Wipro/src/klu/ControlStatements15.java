package klu;
import java.util.Scanner;
public class ControlStatements15 {
public static void main(String[] args) {
	Scanner p=new Scanner(System.in);
	
	int n=p.nextInt();
	int sum=0;
	while(n>0) {
	sum+=n%10;
	n=n/10;
	}
	System.out.println(sum);
	p.close();
}
}
