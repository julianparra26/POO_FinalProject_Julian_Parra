package Data;

import Domain.Store;
import java.io.*;

//En esta clase es para la carga y guardado de los datos que se van a manejar en Tienda,
//Guarda a la clase store, porque está contiene todas las listas necesarias (películas, clientes y alquileres).

public class Serializer {

    private static final String FILE_NAME = "store.dat";//Nombre del archivo donde se guardaran los datos.

    public static void saveStore(Store store) {
        if (store == null) {//Verifcicamos que la tienda no sea nula antes de guardar.
            System.out.println("No hay Store para guardar (es null).");
            return;
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {

            oos.writeObject(store);
            oos.flush();

            // Mensajes que nos sirven de guia par visulaizar los datos guardados.
            System.out.println("Datos guardados correctamente en " + FILE_NAME);
            System.out.println(" Películas guardadas: " + store.getMovies().size());
            System.out.println(" Clientes guardados: " + store.getCustomers().size());
            System.out.println(" Rentals guardados: " + store.getRentals().size());

        } catch (IOException e) {//Una excepcion para guardar los datos.
            System.out.println("Error al guardar los datos: " + e.getMessage());
        }
    }
    
    //Muestra los datos guardados en el archivo store.dat.
    public static Store loadStore() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {//Si no lo encuentra crea uno nuevo.
            System.out.println("No se encontró archivo de datos, se creará una nueva tienda.");
            return new Store();
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(FILE_NAME))) {

            Store store = (Store) ois.readObject();

            // Mensajes que e permiten si estan cargando bien los datos.
            System.out.println("Datos cargados correctamente desde " + FILE_NAME);
            System.out.println("Películas cargadas: " + store.getMovies().size());
            System.out.println("Clientes cargados: " + store.getCustomers().size());
            System.out.println("Rentals cargados: " + store.getRentals().size());
            return store;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar los datos: " + e.getMessage());
            System.out.println("Se creará una nueva tienda vacía.");
            return new Store();
        }
    }
}
