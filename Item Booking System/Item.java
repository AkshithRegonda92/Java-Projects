import java.util.*;

public class Item{
	public String name;
	public String size;
	public String type;
	private List<String> ingredients = new ArrayList<>();
	public int price;
	public int offerPercent;
	public double offerPrice;
	public int slNo;
	
	Item(String name,String size,String type,List<String> ingredients,int price,int offerPercent,int slNo){
		this.name = name;
		this.size = size;
		this.type = type;
		this.ingredients = ingredients;
		this.price = price;
		this.offerPercent = offerPercent;
		this.slNo = slNo;
		
		offerPrice = (double)(this.price*(1-(offerPercent*0.01)));
	}
}
