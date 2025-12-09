/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDateTime;

public class Reserva {

    private Cliente cliente; 
    private Cancha cancha;  
    private int horas;       
    private double totalPagar;
    
    private LocalDateTime fechaRegistro = LocalDateTime.now(); 

    public Reserva(Cliente cliente, Cancha cancha, int horas) {
        this.cliente = cliente;
        this.cancha = cancha;
        this.horas = horas;
        // Calculo matematico simple (Precio de la cancha * horas)
        this.totalPagar = cancha.getPrecioHora() * horas;
    }
    
    public String mostrarReserva() {
        String datos = "CLIENTE: " + cliente.getNombre()
                + " | CANCHA: " + cancha.getTipo()
                + " | HORAS: " + horas
                + " | TOTAL: S/." + totalPagar
                + " | FECHA: " + fechaRegistro + "\n";
        return datos;
    }
    public double getTotalPagar() {
        return totalPagar;
    }
}
