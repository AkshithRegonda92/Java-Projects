import java.util.*;

public class Main{
	public static void main(String[] args){
		System.out.println("-------------Welcome to PIZZA HUT--------------");
		System.out.println("1.New user");
		System.out.println("2.Existing User");
		
		System.out.println("Please enter your choice.");
		
		Scanner s = new Scanner(System.in);
		User u;
		Cart c;

		UserController.initialise();
		ItemController.initialise();
		
		while(true){
			int choice = s.nextInt();
			s.nextLine();
			if(choice == 1){
				String userID;
				String name;
				String mobile;
				String offerCode;
				
				System.out.println("PLease enter your details.");
				System.out.print("UserID : ");
				userID= s.nextLine();
				System.out.println();
				System.out.print("Name : ");
				name = s.nextLine();
				System.out.println();
				System.out.print("Mobile : ");
				mobile = s.nextLine();
				System.out.println();
				System.out.print("OfferCode : ");
				offerCode = s.nextLine();
				System.out.println();
				
				int result = UserController.addUser(userID,name,mobile,offerCode);
				if(result == 1) {
					System.out.println("Account is already created and you are successfully logged in.");
					u = new User(userID,name,mobile,offerCode);
					break;
				}else if(result == 2){
					while(true){
						System.out.println("This usedID is taken please enter an another one.");
						System.out.print("UserID : ");
						userID = s.nextLine();
						int newResult = UserController.addUser(userID,name,mobile,offerCode);
						if(newResult == 3){
							System.out.println("Account is successfully created.");
							break;
						}
					}
					u = new User(userID,name,mobile,offerCode);
					break;
				}else if(result == 3){
					System.out.println("Account is successfully created.");
					u = new User(userID,name,mobile,offerCode);
					break;
				}
				
			}else if(choice == 2){
				while(true){
					System.out.println("Please enter your userID : ");
					String userID = s.nextLine();
					int result = UserController.validateUser(userID);
					if(result == 1){
						System.out.println("You are successfully logged in.");
						u = new User(userID,"","", "");
						break;
					}else{
						System.out.println("No user found with this userID.");
					}
				}
				break;
			}else{
				System.out.println("Please enter a valid choice.");
			}
		}

		System.out.println("----------MENU----------");
		ItemController.displayItems();
		c = new Cart();
		ItemController.takeOrder(c,u,s);
		System.out.println("Visit again!!");
	}
}
