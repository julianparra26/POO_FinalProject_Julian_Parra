package Domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


// Clase que representa la tienda de alquiler de películas. Contiene listas de películas, clientes y alquileres, y métodos para gestionar estas entidades
public class Store implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Movie> movies;
    private ArrayList<Customer> customers;
    private ArrayList<Rental> rentals;

    // Constructor
    public Store() {
        movies = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    // GETTERS

    public ArrayList<Movie> getMovies() {
        return movies;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public ArrayList<Rental> getRentals() {
        return rentals;
    }

    // MÉTODOS DE PELÍCULAS


   // Recorre la lista de películas para evitar duplicados al agregar una nueva película.
    public boolean addMovie(Movie movie) {
        for (Movie m : movies) {
            if (m.getId().equalsIgnoreCase(movie.getId())) {
                System.out.println(" Error: Ya existe una película con el ID " + movie.getId());
                return false;
            }
        }
        movies.add(movie);
        System.out.println(" Película registrada: " + movie.getTitle());
        return true;
    }

    //Busca una película por su ID.
    public Movie findMovieById(String id) {
        for (Movie m : movies) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    //Elimina una película por su ID.
    public boolean deleteMovie(String id) {
        Movie movie = findMovieById(id); //Si existe la pelicula la elimina.
        if (movie != null) {
            movies.remove(movie);
            System.out.println(" Película eliminada correctamente.");
            return true;
        }
        System.out.println(" No se encontró ninguna película con ese ID.");
        return false;
    }

     

    //Devuelve una lista de películas disponibles para alquilar.
    public ArrayList<Movie> getAvailableMovies() {
        ArrayList<Movie> available = new ArrayList<>();
        for (Movie m : movies) {//recorre la lista de peliculas, verificando si estan disponibles.
            if (m.isAvailable()) {
                available.add(m);
            }
        }
        return available;
    }

    //  MÉTODOS DE CLIENTES 

    //Igual que las películas, evita duplicados al agregar un nuevo cliente.
    public boolean addCustomer(Customer customer) {
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(customer.getId())) {
                System.out.println(" Error: Ya existe un cliente con el ID " + customer.getId());
                return false;
            }
        }
        customers.add(customer);
        System.out.println(" Cliente registrado: " + customer.getName());
        return true;
    }


    //Ayuda a econtrar un cliente por su ID.
    public Customer findCustomerById(String id) {
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    // MÉTODOS DE ALQUILER

    // Alquilar una o varias películas para un cliente.
    public boolean rentMovies(List<String> movieIds, String customerId, int days) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {// Si no encuentra el cliente, muestra el false que es un error.
            System.out.println(" Error: Cliente no encontrado.");
            return false;
        }


        // Buscar si ya tiene una renta activa, si lo ya tiene, lo guarda en activeRental.
        Rental activeRental = null;
        for (Rental r : rentals) {
            if (r.getCustomer().getId().equalsIgnoreCase(customerId) && r.isActive()) {
                activeRental = r;
                break;
            }
        }

        // Si no tiene una renta activa, crear una nueva
        if (activeRental == null) {
            activeRental = new Rental(customer, days);
            rentals.add(activeRental);
        }

        boolean anyAdded = false;


        //Recorre la lista de IDs de películas a alquilar.
        for (String id : movieIds) {
            Movie movie = findMovieById(id.trim());
            if (movie != null && movie.isAvailable()) {
                boolean added = activeRental.addMovie(movie);
                if (added) {
                    movie.setAvailable(false);
                    anyAdded = true;
                    System.out.println(" Película añadida con exito: " + movie.getTitle());
                }
            } else {
                System.out.println(" Película con ID " + id + " no disponible o no existe.");
            }
        }

        // si se encontro la pelicula, se agrega al alquiler
        if (anyAdded) {
            System.out.println(" Renta registrada para el cliente: " + customer.getName());
        } else {
            System.out.println(" No se agregaron películas al alquiler.");
        }

        return anyAdded;
    }

    //Devuelve una película específica.
    public double returnMovie(String movieId) {
        for (Rental r : rentals) {
            if (r.isActive()) {
                for (Movie m : r.getMovies()) {
                    if (m.getId().equalsIgnoreCase(movieId)) {
                        double total = r.returnSingleMovie(movieId);
                        System.out.println(" Película devuelta. Total a pagar: $" + total);
                        return total;
                    }
                }
            }
        }
        System.out.println(" No se encontró un alquiler con esa película.");
        return -1; // Este devuelve un valor -1 porque no se encontro el id de esa pelicula
    }

    // Muestra el total de un cliente por todas sus películas alquiladas activas.
    public double getTotalByCustomer(String customerId) {
        double total = 0;
        for (Rental r : rentals) {
            if (r.getCustomer().getId().equalsIgnoreCase(customerId)) {
                for (Movie m : r.getMovies()) {
                    total += r.getRentalDays() * m.getDailyRate();
                }
            }
        }
        System.out.println(" Total acumulado para el cliente: $ " + total);
        return total;
    }

    // Alquilar una película
    public double rentMovie(String movieId, String customerId, int days) {
        ArrayList<String> ids = new ArrayList<>();
        ids.add(movieId);

        boolean success = rentMovies(ids, customerId, days);

        if (success) {
            Movie movie = findMovieById(movieId);
            if (movie != null) {
                return movie.getDailyRate() * days; // total calculado
            }
        }
        return -1; // error no se encontro la pelicula
    }

    public ArrayList<Rental> getAllRentals() {
        return rentals;
    }
}
