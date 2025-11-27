package Domain;

import java.io.Serializable;

//Esta clase representa las pelicualas que van en cada alquiles (Atributos, getters y setters).
public class Movie implements Serializable {
    private static final long serialVersionUID = 1L;

    
    //Atriutos
    private String id;
    private String title;
    private String genre;
    private boolean available;
    private double MoviePrice;
    private String qualification;
    private int duration;
    private String date;

    //Constructor
    public Movie(String id, String title, String genre, double MoviePrice, String qualification,
         int duration, String date) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.MoviePrice = MoviePrice;
        this.qualification = qualification;
        this.available = true; // Toda pelicula nueva esta disponible por defecto.
        this.duration = duration;
        this.date = date;
         
    }



    //Getters Y Setters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getDailyRate() {
        return MoviePrice;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
 
    public void setDailyRate(double newMoviePrice) {
        this.MoviePrice = newMoviePrice;
    }
    public String getQualification() {
        return qualification;
    }
    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
     

    //Nos ayuda a mostrar la informacion de la pelicula de una manera ordenada en el MENU.
    @Override
    public String toString() {
        return String.format("%s | %s | %s | $%.2f | %s | %s | %d mins | %s",
                id, title, genre, MoviePrice, available ? "Disponible" : "Alquilada", qualification, duration, date);
    }
}
