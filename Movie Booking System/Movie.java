import java.util.*;

public class Movie{
    private final String movieID;
    public String movieName;
    public String actor;
    public String actress;
    public String director;
    public String type;
    public List<String> theatres;

    Movie(String movieID,String movieName,String actor,String actress,String director,String type,List<String> theatres){
        this.movieID =  movieID;
        this.movieName = movieName;
        this.actor = actor;
        this.actress = actress;
        this.director = director;
        this.type = type;
        this.theatres = theatres;
    }

    public void display(){
        System.out.println("Movie Name: " + movieName);
        System.out.println("Actor: " + actor);
        System.out.println("Actress: " + actress);
        System.out.println("Director: " + director);
        System.out.println("Genre: " + type);
        System.out.println("Theatres: " + theatres);
    }
}