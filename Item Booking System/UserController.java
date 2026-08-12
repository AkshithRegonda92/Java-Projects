import java.util.*;

public class UserController{
	private static final List<User> users = new ArrayList<>();
	
	public static void initialise(){
		users.add(new User("Akshith9816","Akshith","9100924685","Super60"));
		users.add(new User("Ram01","Ram","9959924685",""));
	}
	
	public static int addUser(String userID,String name,String mobileNumber,String offerCode){
		User curr = new User(userID,name,mobileNumber,offerCode);
		for(User u : users){
			if(Objects.equals(u.getUserID(), userID)){
				if(u.check(curr)) return 1; //1 indicates user account is already created;
				else return 2; //2 indicates this userID is taken;
			}
		}
		
		users.add(curr);
		return 3; //3 indicates new user account is successfully created;
	}
	
	public static int validateUser(String userID){
		for(User u : users){
			if(Objects.equals(u.getUserID(), userID)) return 1; //1 indicates user is successfully logged in. 
		}
		
		return 0; //no user found.
	}
	
	public static void viewUserDetails(String userID){
	
		for(User u : users){
			if(Objects.equals(u.getUserID(), userID)){
				System.out.println("Name : " + u.name);
				System.out.println("UserID : " + u.getUserID());
				System.out.println("Mobile Number : " + u.mobileNumber);
				System.out.println("Reward points : " + u.getRewardPoints());
				System.out.println("Offer code : " + u.getOfferCode());
				
				return;
			}
		}
	}
}
