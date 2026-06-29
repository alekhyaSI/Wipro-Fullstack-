package klu;
import java.util.Scanner;
public class ControlStatements8 {
	


	    public static void main(String[] args) {

	        Scanner p = new Scanner(System.in);

	        char ch = p.next().charAt(0);

	        if (Character.isLowerCase(ch)) {
	            System.out.println(Character.toUpperCase(ch));
	        } else if (Character.isUpperCase(ch)) {
	            System.out.println(Character.toLowerCase(ch));
	        } else {
	            System.out.println("Not an alphabet");
	        }

	        p.close();
	    }
	}

/*| Characters | ASCII Range |
| ---------- | ----------: |
| A–Z        |       65–90 |
| a–z        |      97–122 |
| 0–9        |       48–57 |
*/

/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            ch = (char)(ch - 32);
            System.out.println(ch);
        }
        else if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32);
            System.out.println(ch);
        }
        else {
            System.out.println("Not an alphabet");
        }

        sc.close();
    }
}*/