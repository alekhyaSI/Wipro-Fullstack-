package klu;
import java.util.*;
public class Controlstatements2 {

	public static void main(String args[]) {
	Scanner p=new Scanner(System.in);
	int n=p.nextInt();
	int m=p.nextInt();
	boolean f = false;
	if(n>0 && m>0) {
		if(n%10 == m%10) {
			f=true;
			
		}
	}
	System.out.println(f);
	p.close();
}
}
