/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Contenedores;

import java.util.ArrayList;
import java.util.Iterator;
import Modelo.Reserva;

public class ListaReservas {

    private static ArrayList<Reserva> reservas = new ArrayList();

    public static void agregar(Reserva res) {
        reservas.add(res);
    }

    public static String listar() {
        StringBuilder lista = new StringBuilder();
        Iterator<Reserva> iterando = reservas.iterator();

        while (iterando.hasNext()) {
            Reserva res = iterando.next();

            lista.append(res.mostrarReserva()).append("\n");
        }
        return lista.toString();
    }
}
