import java.util.*;

public class Theatre{
    private String theatreID;
    public String category;
    public int rating;
    // public String[] seatType = {"VIP","Regular"};
    // public int[] maxSeats = new int[2];;
    // public int[] occupiedSeats = new int[2];

    public Map<String,List<Integer>> seatType = new HashMap<>();
}