import java.util.*;

public class Cart{
	List<Item> selectedItems = new ArrayList<>();
	
	public void reviewCart(User u, Scanner s){
		System.out.println("You have " + selectedItems.size() + " items checked in your cart!");
		int count = 1;
		
		for(Item i : selectedItems){
			System.out.println("Item " + count);
			System.out.println("SlNo : " + i.slNo);
			System.out.println("Name : " + i.name);
			System.out.println("Size : " + i.size);
			System.out.println("Price : " + i.price);
			System.out.println("Discounted Price : " + (i.price*(1-(i.offerPercent*0.01))));
			System.out.println();
			System.out.println();
			
			count++;
		}
		
		System.out.println("Please select the next move!");
		System.out.println("1.Add more items");
		System.out.println("2.Proceed to the payment");
		System.out.println("3.Remove items");
		
		System.out.println("PLease enter your choice : ");
		
		while(true){
			int choice = s.nextInt();
			s.nextLine();
			
			if(choice == 1){
				ItemController.displayItems();
				ItemController.takeOrder(this,u,s);
				break;
			}else if(choice == 2){
				this.payBill(u,s);
				break;
			}else if(choice == 3){
				this.removeItem(u,s);
				break;
			}else{
				System.out.println("Please enter a valid choice.");
			}
		}
	}
	
	public void payBill(User u, Scanner s){
		double totalAmount = 0;
		
		for(Item i : selectedItems){
			totalAmount += i.offerPrice;
		}
		
		double amountAfterUsingRewardPoints;
		
		if(u.getRewardPoints() * 2 < totalAmount) amountAfterUsingRewardPoints = totalAmount - u.getRewardPoints() * 2 ;
		else amountAfterUsingRewardPoints = 0;
		
		double amountAfterUsingOfferCode = totalAmount;
		
		if("User100".equals(u.getOfferCode())) amountAfterUsingOfferCode = totalAmount - 100;
		else if("FIRST50".equals(u.getOfferCode())) amountAfterUsingOfferCode = totalAmount / 2.0;
		
		System.out.println("PLease select an option");
		System.out.println("1.Use reward points");
		System.out.println("2.User my offercode");
		System.out.println("3.Pay the total amount");
		
		System.out.println("Enter your choice : ");
		
		while(true){
			int choice = s.nextInt();
			s.nextLine();
			if(choice == 1){
				System.out.println("Your total bill is : " + amountAfterUsingRewardPoints);
				System.out.println("Thankyou for ordering!!");
				
				u.setRewardPoints(u.getRewardPoints() + (int)(amountAfterUsingRewardPoints * 0.05));
				
				System.out.println((int)(amountAfterUsingRewardPoints * 0.05) + " reward points have been added to your account.");
				
				break;
			}else if(choice == 2){
				System.out.println("Your total bill is : " + amountAfterUsingOfferCode);
				System.out.println("Thankyou for ordering!!");
				
				u.setRewardPoints(u.getRewardPoints() + (int)(amountAfterUsingOfferCode * 0.05));
				
				System.out.println((int)(amountAfterUsingOfferCode * 0.05) + " reward points have been added to your account.");
				
				break;
			}else if(choice == 3){
				System.out.println("Your total bill is : " + totalAmount);
				System.out.println("Thankyou for ordering!!");
				
				u.setRewardPoints(u.getRewardPoints() + (int)(totalAmount * 0.05));
				
				System.out.println((int)(totalAmount * 0.05) + " reward points have been added to your account.");
				
				break;
			}else{
				System.out.println("Please enter a valid choice");
			}
		}
		
		
	}
	
	public void removeItem(User u, Scanner s){
		
		System.out.println("Enter -1 if you want to stop!");
		System.out.println("Please enter the SlNo of the items you want to remove : ");
		
		
		while(true){
			int choice = s.nextInt();
			s.nextLine();
			
			if(choice == -1) break;
			boolean found = false;
			for(Item i : selectedItems){
				if(choice == i.slNo){
					selectedItems.remove(i);
					System.out.println("Item " + i.name + " has been removed from your cart.");
					found = true;
					break;
				}
			}
			if(!found){
				System.out.println("Please enter a valid SlNo : ");
			}
		}
		
		System.out.println("PLease select the next move : ");
		System.out.println("1.Remove more items");
		System.out.println("2.Add more items");
		System.out.println("3.Pay Bill");
		System.out.println("4.Review Cart");
		
		System.out.println("Please enter your choice : ");
		
		while(true){
			int choice = s.nextInt();
			s.nextLine();
			
			if(choice == 1){
				this.removeItem(u,s);
				break;
			}
			else if(choice == 2){
				ItemController.takeOrder(this,u,s);
				break;
			}else if(choice == 3){
				this.payBill(u,s);
				break;
			}else if(choice == 4){
				this.reviewCart(u,s);
				break;
			}else{
				System.out.println("Please enter a valid choice : ");
			}
		}
		
	}
}
