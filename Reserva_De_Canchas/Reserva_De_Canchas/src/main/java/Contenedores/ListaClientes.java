/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Contenedores;

import Modelo.Cliente;
import java.util.ArrayList;
import java.util.Iterator;


public class ListaClientes {
 
    private static ArrayList<Cliente> clientes = new ArrayList(); 

    public static void agregar(Cliente cli) {
        clientes.add(cli);
    }

    public static void eliminar(Cliente cli) {
        clientes.remove(cli);
    }

    public static boolean buscar(Cliente cli) {
        return clientes.contains(cli);
    }

    public static String mostrar() {
        StringBuilder lista = new StringBuilder();
        Iterator <Cliente> li = clientes.iterator();
        
        // Tu estilo con while e Iterator
        while (li.hasNext()) {
            Cliente cli = li.next();
            lista.append(cli.mostrarCliente());
        }
        return lista.toString();
    }
    
    public static Cliente buscarClienteDNI(String dni) {
        return clientes.stream().filter(p->p.getDni().equals(dni)).findFirst().orElse(null);
    }
}


