package klu;

import java.util.Scanner;

public class ControlStatements5 {
	
	    public static void main(String[] args) {
	    	Scanner p=new Scanner(System.in);
	    	 char ch1 = p.next().charAt(0);
	    	 char ch2 = p.next().charAt(0);
	        if (ch1 < ch2) {
	            System.out.println(ch1 + "," + ch2);
	        } else {
	            System.out.println(ch2 + "," + ch1);
	        }
	        p.close();
	    }
	}

