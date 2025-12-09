/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Cancha {
    
    
    private int id;
    private String nombre;
    private String codigo;
    private String tipo;
    private double precioHora;

    public Cancha(String codigo, String tipo, double precioHora) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.precioHora = precioHora;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) {
        this.precioHora = precioHora;
    }

    public String mostrarCancha() {
        String datos = "Codigo: " + codigo + " | Tipo: " + tipo + " | Precio x Hora: S/." + precioHora + "\n";
        return datos;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Cancha otra = (Cancha) obj;
        return codigo.equals(otra.codigo);
    }

    public int hashCode() {
        return codigo.hashCode();
    }
}
