import java.util.*;

public class ItemController{
	private static final List<Item> items = new ArrayList<>();
	
	public static List<String> createList(String[] s){
		List<String> ingredients = new ArrayList<>();
		
		for(int i=0;i<s.length;i++){
			ingredients.add(s[i]);
		}
		
		return ingredients;
		
	}
	
	public static void initialise(){
		items.add(new Item("Margerita","Small","v",ItemController.createList(new String[]{"Maida","Sugar","Origano","SecretIngredient101","Sauce"}),129,20,1));
		items.add(new Item("Onion Garlic","Medium","v",ItemController.createList(new String[]{"Maida","Sugar","Origano","SecretIngredient101","Sauce"}),149,15,2));
		items.add(new Item("Chicken Maxx","Large","nv",ItemController.createList(new String[]{"Maida","Sugar","Origano","SecretIngredient101","Sauce"}),329,10,3));
		items.add(new Item("Loaded Veg","Medium","v",ItemController.createList(new String[]{"Maida","Sugar","Origano","SecretIngredient101","Sauce"}),169,20,4));
		items.add(new Item("Mexican Loaded","Large","nv",ItemController.createList(new String[]{"Maida","Sugar","Origano","SecretIngredient101","Sauce"}),269,20,5));
	}
	
	public static void displayItems(){
		for(Item i : items){
			System.out.println("Item " + i.slNo);
			System.out.println("Name : " + i.name);
			if("v".equals(i.size)) System.out.println("Size : Veg");
			else System.out.println("Size : NonVeg");
			System.out.println("Price : " + i.price);
			System.out.println("Offer : " + i.offerPercent + "%");
			System.out.println();
			System.out.println();
		}
	}
	
	public static void takeOrder(Cart c,User u,	Scanner s){
		System.out.println("----Please enter the serial number of the item you want to select one by one----");
		System.out.println("---------------------Enter -1 if you want to stop-------------------------------");
		System.out.print("Select items : ");

		while(true){
			int choice = s.nextInt();
			
			if(choice == -1) break;
			else if(choice<1 || choice>5) System.out.println("Please enter a valid number.");
			else c.selectedItems.add(items.get(choice-1));
		}
		
		System.out.println("All the items have been added to you cart");
		System.out.println("Please proceed to the next step.");
		System.out.println();
		System.out.println("1.Review your cart");
		System.out.println("2.Proceed to the payment");
		
		System.out.println("Please enter your choice : ");
		
		while(true){
			int nextStep = s.nextInt();
		
			if(nextStep == 1){
				c.reviewCart(u,s);
				break;
			}else if(nextStep == 2){
				c.payBill(u,s);
				break;
			}else{
				System.out.println("Please enter a valid choice!!");
			}
		}
		
	}
	
}
