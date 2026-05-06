import java.rmi.*;
import java.util.*;

public class Client{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		try{
			String serverUrl = "rmi://localhost/Server";
			ServerIntf serverIntf = (ServerIntf) Naming.lookup(serverUrl);

			System.out.println("Enter num1:");
			double num1 = sc.nextDouble();

			System.out.println("Enter num2:");
			double num2 = sc.nextDouble();

			System.out.println("FirstNum is:"+num1);
			System.out.println("SecondNum is:"+num2);

			System.out.println("------Results------");

			System.out.println("Addition is:"+ serverIntf.Addition(num1,num2));
			System.out.println("Substraction is:"+ serverIntf.Substraction(num1,num2));
			System.out.println("Multiplication is:"+ serverIntf.Multiplication(num1,num2));
			System.out.println("Division is:"+ serverIntf.Division(num1,num2));
		}
		catch(Exception e){
			System.out.println("Exception Occured At Client!"+e.getMessage());
		}
	}
}
