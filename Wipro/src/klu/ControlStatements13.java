package klu;
import java.util.*;

public class ControlStatements13 {
public static void main(String[] args) {
	Scanner p=new Scanner(System.in);
	int n=p.nextInt();
	int c=0;
	for(int i=1;i<=n;i++) {
		if(n%i==0) {
			c++;
		}
	}
	if (c==2) {
		System.out.println("Prime Number");
		
	}
	else {
		System.out.println("Not a Prime Number");
	}
	p.close();
}
}
