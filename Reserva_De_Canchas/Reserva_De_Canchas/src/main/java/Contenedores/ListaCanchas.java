/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Contenedores;

import java.util.ArrayList;
import java.util.Iterator;
import Modelo.Cancha;

public class ListaCanchas {

    private static ArrayList<Cancha> canchas = new ArrayList();

    public static void agregar(Cancha can) {
        canchas.add(can);
    }

    public static void eliminar(Cancha can) {
        canchas.remove(can);
    }

    public static boolean buscar(Cancha can) {
        return canchas.contains(can);
    }

    public static String mostrar() {
        StringBuilder lista = new StringBuilder();
        Iterator<Cancha> li = canchas.iterator();

        while (li.hasNext()) {
            Cancha can = li.next();
            lista.append(can.mostrarCancha());
        }
        return lista.toString();
    }

    public static Cancha buscarCanchaCodigo(String codigo) {
        return canchas.stream().filter(p -> p.getCodigo().equals(codigo)).findFirst().orElse(null);
    }
}
