/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class Cliente {

    private int id;            // <-- AGREGADO para la BD
    private String nombre;
    private String dni;
    private String telefono;

    // Constructor con ID (para leer desde la BD)
    public Cliente(int id, String nombre, String dni, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
    }

    // Constructor sin ID (para insertar un nuevo cliente)
    public Cliente(String nombre, String dni, String telefono) {
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
    }

    // GETTERS Y SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Mostrar información
    public String mostrarCliente() {
        return "ID: " + id + " | DNI: " + dni + " | Nombre: " + nombre + " | Telf: " + telefono + "\n";
    }

    // Comparación por DNI
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cliente otro = (Cliente) obj;
        return dni.equals(otro.dni);
    }

    @Override
    public int hashCode() {
        return dni.hashCode();
    }
}

