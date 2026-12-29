package placement;
import java.util.*;
import java.util.regex.*;
public class String6email {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the email:");
		String s=sc.next();
		if(s.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}$")){
			System.out.println("Valid");
		}
		else {
			System.out.println("not valid");
		}

	}

}
