package ui;

import Domain.*;

import java.util.ArrayList;
import java.util.List;
import Data.Serializer;

// Archivo de pruebas del sistema (menú de consola)
public class Menu {
    private Store store;

    // Se carga la tienda al iniciar el menu.
    public Menu(Store store) {
        this.store = Serializer.loadStore();
    }

    public void show() {
        while (true) {
            Console.writeLine("  SISTEMA DE ALQUILER DE PELÍCULAS");
            Console.writeLine("1. Registrar película");
            Console.writeLine("2. Registrar cliente");
            Console.writeLine("3. Listar películas disponibles");
            Console.writeLine("4: Listar los clientes registrados");
            Console.writeLine("5. Alquilar película");
            Console.writeLine("6. Devolver película");
            Console.writeLine("7. Devolver todas las películas de un alquiler");
            Console.writeLine("8. Listar todos los alquileres");
            Console.writeLine("9. Resumen de la tienda");
            Console.writeLine("10. Salir");

            String op = Console.readLine("Seleccione una opción: ");
            switch (op) {
                case "1" -> registerMovie();
                case "2" -> registerCustomer();
                case "3" -> listAvailableMovies();
                case "4" -> listCustomers();
                case "5" -> rentMovie();
                case "6" -> returnMovie();
                case "7" -> returnAllMovies();
                case "8" -> listRentals();
                case "9" -> summaryStore();
                case "10" -> {

                    Console.writeLine(" Saliendo del sistema...");
                    Serializer.saveStore(store);

                    return;

                }
                default -> Console.writeLine(" Opción inválida. Intente nuevamente.");
            }
        }
    }

    // Registrar una nueva película
    private void registerMovie() {

        // Aqui se muestra la entrada de datos para registrar una nueva pelicula, con
        // sus validaciones.
        String id = Console.readLine("ID de la película: ");

        String title = "";
        boolean validTitle = false;

        while (!validTitle) {
            try {
                title = Console.readLine("Título: ").trim();

                if (title.isEmpty())
                    throw new IllegalArgumentException("El título no puede estar vacío.");

                if (title.matches("\\d+"))
                    throw new IllegalArgumentException("El título no puede ser solo números.");

                validTitle = true;

            } catch (IllegalArgumentException e) {
                Console.writeLine("Error: " + e.getMessage());
            }
        }

        String genre = "";

        boolean validGenre = false;

        while (!validGenre) {
            try {
                Console.writeLine(
                        "Selecciona alguno de esto generos: Accion, Comedia, Drama, Terror, Thriller, Aventura, Animacion");
                genre = Console.readLine("Género: ");

                // Convertimos a minúscula para evitar problemas con mayúsculas
                String g = genre.trim().toLowerCase();

                // Verificamos si el género es válido
                if (g.equals("accion") || g.equals("comedia") || g.equals("drama") ||
                        g.equals("terror") || g.equals("thriller") || g.equals("aventura") ||
                        g.equals("animacion")) {

                    validGenre = true;
                } else {
                    throw new IllegalArgumentException("Género no permitido.");
                }

            } catch (IllegalArgumentException e) {
                Console.writeLine("Error: " + e.getMessage());
                Console.writeLine("Por favor, seleccione un género válido.\n");
            }
        }

        String qualification = Console.readLine("Clasificación: ");

        int duration = 0;
        boolean validDuration = false;

        while (!validDuration) {
            try {
                String input = Console.readLine("Duración (en minutos): ").trim();

                if (!input.matches("\\d+"))
                    throw new NumberFormatException("La duración debe contener solo números.");

                duration = Integer.parseInt(input);

                if (duration <= 0)
                    throw new NumberFormatException("La duración debe ser mayor que 0.");

                validDuration = true;

            } catch (NumberFormatException e) {
                Console.writeLine(" Error: " + e.getMessage());
            }
        }

        String date = Console.readLine("Fecha de lanzamiento (DD/MM/AAAA): ");

        double rate = 0;
        boolean validRate = false;

        while (!validRate) {
            try {
                String input = Console.readLine("Tarifa diaria: ").trim();

                if (!input.matches("\\d+(\\.\\d+)?"))
                    throw new NumberFormatException("La tarifa debe ser un número o un decimal.");

                rate = Double.parseDouble(input);

                if (rate <= 0)
                    throw new NumberFormatException("La tarifa debe ser mayor que 0.");

                validRate = true;

            } catch (NumberFormatException e) {
                Console.writeLine(" Error: " + e.getMessage());
            }
        }

        store.addMovie(new Movie(id, title, genre, rate, qualification, duration, date));
        Console.writeLine(" Película registrada exitosamente.");
    }

    // Registrar un nuevo cliente, nuevamente con validaciones.
    private void registerCustomer() {
        String id = "";
        boolean validId = false;

        while (!validId) {
            try {
                id = Console.readLine("ID del cliente: ").trim();

                if (id.isEmpty())
                    throw new IllegalArgumentException("El ID no puede estar vacío.");

                if (!id.matches("\\d+"))
                    throw new IllegalArgumentException("El ID solo puede contener números.");

                validId = true;

            } catch (IllegalArgumentException e) {
                Console.writeLine("Error: " + e.getMessage());
            }
        }

        String name = "";
        boolean validName = false;

        while (!validName) {
            try {
                name = Console.readLine("Nombre del cliente: ").trim();

                if (name.isEmpty())
                    throw new IllegalArgumentException("El nombre no puede estar vacío.");

                validName = true;

            } catch (IllegalArgumentException e) {
                Console.writeLine("Error: " + e.getMessage());
            }
        }

        String phone = Console.readLine("Número de teléfono: ");

        String email = Console.readLine("Correo electrónico: ");

        store.addCustomer(new Customer(id, name, phone, email));
        Console.writeLine(" Cliente registrado correctamente.");
    }

    // Mostrar todas las películas disponibles
    private void listAvailableMovies() {
        List<Movie> available = store.getAvailableMovies();
        if (available.isEmpty()) { // Si esta vacia, no hay peliculas disponibles.
            Console.writeLine(" No hay películas disponibles.");
            return;
        }

        Console.writeLine("\n Películas disponibles:");
        for (Movie m : available) {
            System.out.println(m);
        }

    }

    // Alquilar una película
    private void rentMovie() {
        Console.writeLine("¿Desea alquilar una sola película o varias?");
        Console.writeLine("1. Una película");
        Console.writeLine("2. Varias películas");

        String option = Console.readLine("Seleccione una opción (1 o 2): ");

        switch (option) {
            case "1" -> rentSingleMovie();
            case "2" -> rentMultipleMovies();
            default -> Console.writeLine("Opción inválida.");
        }
    }

    private void rentSingleMovie() {
        String movieId = Console.readLine("ID de la película: ");
        String customerId = Console.readLine("ID del cliente: ");
        int days;

        try {
            days = Integer.parseInt(Console.readLine("¿Cuántos días?: "));
        } catch (NumberFormatException e) {
            Console.writeLine("Número de días inválido.");
            return;
        }

        double total = store.rentMovie(movieId, customerId, days);
        if (total > 0) {
            Console.writeLine("Película alquilada.");
            Console.writeLine("Total: $" + total);
        } else {
            Console.writeLine("Error en el alquiler.");
        }
    }

    private void rentMultipleMovies() {
        String customerId = Console.readLine("ID del cliente: ");
        int days;

        try {
            days = Integer.parseInt(Console.readLine("¿Cuántos días?: "));
        } catch (NumberFormatException e) {
            Console.writeLine("Número de días inválido.");
            return;
        }

        ArrayList<String> movieIds = new ArrayList<>();

        Console.writeLine("Ingrese IDs de películas. ENTER vacío para terminar.");

        while (true) {
            String id = Console.readLine("ID: ");
            if (id.isEmpty())
                break;
            movieIds.add(id);
        }

        if (movieIds.isEmpty()) {
            Console.writeLine("No ingresó ninguna película.");
            return;
        }

        boolean ok = store.rentMovies(movieIds, customerId, days);

        if (ok) {
            Console.writeLine("Alquiler de varias películas exitoso.");
        } else {
            Console.writeLine("Error al alquilar películas.");
        }
    }

    // Devolver una película
    private void returnMovie() {
        String movieId = Console.readLine("ID de la película a devolver: ");
        double rent = store.returnMovie(movieId);

        if (rent < 0) {
            Console.writeLine(" No se encontró un alquiler activo para esa película.");
        } else {
            Console.writeLine(" Película devuelta. Total pagado: $" + rent);
        }
    }

    // Devolver todas las películas de un cliente
    private void returnAllMovies() {
        String customerId = Console.readLine("Ingrese el ID del cliente: ");

        // Buscar el rental activo del cliente
        Rental activeRental = null;

       //Recorremo las rentas de la tienda para encontrar el alquiler activo del cliente.
        for (Rental r : store.getRentals()) {
            if (r.getCustomer().getId().equalsIgnoreCase(customerId) && r.isActive()) {
                activeRental = r;
                break;
            }
        }

        if (activeRental == null) {
            Console.writeLine("Este cliente no tiene alquileres activos.");
            return;
        }

        // Calcular el total y devolver todas las películas
        double total = activeRental.returnAllMovies();
        Console.writeLine("Todas las películas fueron devueltas correctamente.");
        Console.writeLine("Total a pagar por el cliente: $" + total);
    }

    private void listCustomers() {
        List<Customer> customers = store.getCustomers();
        Console.writeLine("DEBUG: tamaño de lista de clientes = " + customers.size());

        if (customers.isEmpty()) {
            Console.writeLine("No hay clientes registrados.");
            return;
        }

        Console.writeLine(" LISTA DE CLIENTES ");
        for (Customer c : customers) {
            Console.writeLine("ID: " + c.getId() + " | Nombre: " + c.getName() + " | Teléfono: " + c.getPhoneNumber() +
                    " | Email: " + c.getEmail());
        }
    }

    // Mostrar todas las rentas registradas
    private void listRentals() {
        List<Rental> rentals = store.getAllRentals();
        if (rentals.isEmpty()) {
            Console.writeLine(" No hay registros de alquileres.");
            return;
        }

        Console.writeLine("\n Historial de Alquileres:");

        rentals.forEach(System.out::println);
    }

    private void summaryStore() {
        Console.writeLine("RESUMEN DE LA TIENDA ");
        Console.writeLine("Total de películas: " + store.getMovies().size());
        Console.writeLine("Total de clientes: " + store.getCustomers().size());
        Console.writeLine("Total de alquileres: " + store.getRentals().size());

        Console.writeLine("\n Lista de todas las peliculas de la tienda ");
        if (store.getMovies().isEmpty()) {
            Console.writeLine("No hay películas registradas.");
        } else {
            for (Movie movies : store.getMovies()) {
                Console.writeLine(movies.toString());
            }
        }

        Console.writeLine("\n Lista de los clientes registrados de la tienda ");
        if (store.getCustomers().isEmpty()) {
            Console.writeLine("No hay clientes registrados.");
        } else {
            for (Customer customers : store.getCustomers()) {
                Console.writeLine(customers.toString());
            }
        }

        Console.writeLine("\n Lista de todos los alquileres Tienda");
        if (store.getRentals().isEmpty()) {
            Console.writeLine("No hay alquileres registrados.");
        } else {
            for (Rental rentals : store.getRentals()) {
                Console.writeLine(rentals.toString());

            }
        }
    }

}
