import java.util.*;

public class User{
	private final String userID;
	public String name;
	public String mobileNumber;
	private int rewardPoints;
	private final String offerCode;
	
	User(String userID,String name,String mobileNumber,String offerCode){
		this.userID = userID;
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.offerCode = offerCode;
	}
	
	public String getUserID(){
		return this.userID;
	}
	
	public String getOfferCode(){
		return this.offerCode;
	}
	
	public int getRewardPoints(){
		return this.rewardPoints;
	}

	public boolean check(User u){
		return Objects.equals(this.userID, u.userID)
			&& Objects.equals(this.name, u.name)
			&& Objects.equals(this.mobileNumber, u.mobileNumber)
			&& Objects.equals(this.offerCode, u.offerCode);
	}

	public void setRewardPoints(int rewardPoints){
		this.rewardPoints = rewardPoints;
	}
	
	
}
