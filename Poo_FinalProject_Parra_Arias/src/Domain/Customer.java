package Domain;

import java.io.Serializable;

// Clase simple que representa a un cliente con atibutos basicos.
public class Customer implements Serializable {// Implementacion del Serializable, para guardar los datos del cliente.
    private static final long serialVersionUID = 1L; // Necesario para el Serializable.

    // Atriutos
    private String id;
    private String name;
    private String phoneNumber;
    private String email;

    // Constructor
    public Customer(String id, String name, String phone, String newEmail) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phone;
        this.email = newEmail;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    // Esta clase nos ayuda a mostrar la informacion del cliente de una manera
    // ordenada.
    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s ", id, name, phoneNumber, email);
    }
}
