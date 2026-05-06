import java.rmi.*;

public class Server{
	public static void main(String[] args){
		try{
			ServerImp serverImp = new ServerImp();
			Naming.rebind("Server",serverImp);

			System.out.println("Server Start..");
		}
		catch(Exception e){
			System.out.println("Exception occured At Server!"+ e.getMessage());
		}

	}
}
