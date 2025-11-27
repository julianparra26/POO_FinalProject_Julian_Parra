package Domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


//Esta clase representa un alquiler de peliculas por parte de un cliente.
public class Rental implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Movie> movies; // Un alquiler puede tener varias películas
    private Customer customer;// Asociacion con un cliente
    private int rentalDays; // cantidad de días que el cliente alquila las películas
    private boolean active; // indica si el alquiler sigue activo o ya se devolvió

    // Constructor
    public Rental(Customer customer, int rentalDays) {
        this.customer = customer;
        this.rentalDays = rentalDays;
        this.movies = new ArrayList<>();
        this.active = true; // Por defecto culquier alquiler nuevo está activo.
    }

    // Agrega una película si está disponible, devuelve true si se agregó exitosamente. 
    public boolean addMovie(Movie movie) {
        if (movie == null) //Si la pelicula es nula, no se puede agregar.
            return false;
        if (!movie.isAvailable()) //Si la pelicula no esta disponible, no se puede agregar.
            return false;
        movies.add(movie);// Agregar la película al alquiler
        movie.setAvailable(false);// Marcar la película como no disponible
        return true;
    }

    // Quita una película del alquiler por su ID. Devuelve true si se quitó exitosamente.
    public boolean removeMovieById(String movieId) {
        if (movieId == null) //Si el id es nulo, no se puede eliminar.
            return false;
        for (int i = 0; i < movies.size(); i++) { //Recorre la lista de pelicula del alquiler.
            if (movies.get(i).getId().equalsIgnoreCase(movieId)) {
                movies.remove(i);
                return true;
            }
        }
        return false;
    }


    //Devuelve una sola película del alquiler y calcula el costo.
    public double returnSingleMovie(String movieId) {
        if (movieId == null)
            return -1; // ID inválido

        Movie tMovie= null;
        for (Movie m : movies) { //Busca la pelicula en la lista de peliculas del alquiler.
            if (m.getId().equalsIgnoreCase(movieId)) {
                tMovie = m;
                break;
            }
        }
        //Si no existe dentro del alquiler, retorna error
        if (tMovie == null)
            return -1;

        double fee = rentalDays * tMovie.getDailyRate();//Calcula el costo por dias.

        // Marcar película disponible y quitarla del alquiler
        tMovie.setAvailable(true);
        removeMovieById(movieId);

        // Si ya no quedan películas, marcar el alquiler como cerrado
        if (movies.isEmpty()) {
            active = false;
        }

        return fee;
    }

    //Devuelve todas las películas del alquiler y calcula el costo total.
    public double returnAllMovies() {

        double total = 0;
        for (Movie m : movies) {
            total += rentalDays * m.getDailyRate(); // Calcula el costo total
            m.setAvailable(true); // Marca cada película como disponible
        }
        movies.clear();// Limpia la lista de películas
        active = false; // Marca el alquiler como cerrado
        return total;
    }

    // Getters
    public List<Movie> getMovies() {
        return movies;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public boolean isActive() {
        return active;
    }

    // Muestra la información del alquiler de forma legible.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente: ").append(customer.getName())
                .append(" | Días de alquiler: ").append(rentalDays)
                .append(" | Estado: ").append(active ? "Activo" : "Finalizado")
                .append("\nPelículas:\n");
        for (Movie m : movies) {
            sb.append(" - ").append(m.getTitle()).append(" (ID: ").append(m.getId()).append(")\n");
        }
        return sb.toString();
    }
}
