/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.sistemadeturnos;

import Cliente.Cliente;
import TurnoModel.TurnoModel;
import java.util.Scanner;

/**
 *
 * @author anthony
 */
public class SistemadeTurnos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
    TurnoModel model = new TurnoModel(5);
    boolean salir = false;

    System.out.println("Sistema de Turnos - Cola Circular");

        while (!salir) {
            System.out.println("\nOpciones:");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Atender cliente");
            System.out.println("3. Ver siguiente");
            System.out.println("4. Mostrar estado de la cola");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.print("Ingrese nombre del cliente: ");
                    String nombre = sc.nextLine().trim();
                    if (nombre.isEmpty()) {
                        System.out.println("Nombre no puede estar vacio.");
                    } else if (model.estaLlena()) {
                        System.out.println("La cola esta llena.");
                    } else {
                        Cliente c = model.agregarCliente(nombre);
                        System.out.println("Ingreso → " + c);
                        System.out.println("Estado actual: " + model.estado());
                    }
                    break;
                case "2":
                    if (model.estaVacia()) {
                        System.out.println("La cola esta vacia.");
                    } else {
                        Cliente atendido = model.atender();
                        System.out.println("Atendido → " + atendido);
                        System.out.println("Estado actual: " + model.estado());
                    }
                    break;
                case "3":
                    if (model.estaVacia()) {
                        System.out.println("No hay clientes en la cola.");
                    } else {
                        System.out.println("Siguiente → " + model.siguiente());
                    }
                    break;
                case "4":
                    System.out.println("Estado de la cola: " + model.estado() + " (tam=" + model.getSize() + ")");
                    break;
                case "5":
                    salir = true;
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }
}