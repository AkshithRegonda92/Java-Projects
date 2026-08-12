import java.util.*;

public class Controller{

    public static final ArrayList<Movie> movies = new ArrayList<>();
    public static final ArrayList<Theatre> theatres = new ArrayList<>();

    void initialise(){
        movies.add(new Movie("HOLY1001","Spider Brand New Day","Tom Holland","Sadie Sink","James","SCI-FI",new ArrayList<>(Arrays.asList("PVR","GEMINI","ASIAN SRINIVASA","GMR"))));
        movies.add(new Movie("TOLY1001","PARADISE","NANI","KAYADU LOHAR","SATTHI","ACTION",new ArrayList<>(Arrays.asList("VENKATESHWARA","GEMINI","PADMAVATHI","INOX"))));
        movies.add(new Movie("TOLY1002","VARNASI","MAHESH BABU","PRIYANKA","RAJAMOULI","SCI-FI",new ArrayList<>(Arrays.asList("BHAVANI","ASIAN ASHOKA","PVR","KVR"))));
        movies.add(new Movie("TOLY1003","SPIRIT","PRABHAS","TRIPTI DIMRI","SANDEEP REDDY VANGA","ACTION",new ArrayList<>(Arrays.asList("PVR","GEMINI","ASIAN SRINIVASA","GMR"))));
        movies.add(new Movie("TOLY1004","ADARSHA KUTUMBHAM","VENKATESH","SRINIDHI SHETTY","RAHUL","COMEDY",new ArrayList<>(Arrays.asList("VENKATESHWARA","GEMINI","ASIAN SRINIVASA","BHAVANI"))));
    }


}