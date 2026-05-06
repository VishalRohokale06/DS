import java.rmi.*;
import java.rmi.server.*;

public class ServerImp extends UnicastRemoteObject implements ServerIntf{
	public ServerImp()throws RemoteException{
		
	}

	public double Addition(double num1,double num2)throws RemoteException{
		return num1+num2;
	}
	
	public double Substraction(double num1,double num2)throws RemoteException{
		return num1-num2;
	}

	public double Multiplication(double num1,double num2)throws RemoteException{
		return num1*num2;
	}

	public double Division(double num1,double num2)throws RemoteException{
		double div=0;
		if(num2!=0){
			div = num1/num2;
		}else{
			System.out.println("Can't Divide by 0");
		}
		return div;
	}
}
