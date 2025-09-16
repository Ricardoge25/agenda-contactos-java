package com.ricardoge.agendacontactos;

import com.ricardoge.agendacontactos.modelo.Agenda;
import com.ricardoge.agendacontactos.modelo.Contacto;

import java.util.Scanner;

public class EjemploAgendaContactos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Agenda agenda = new Agenda();
        menu(agenda, scanner);
        scanner.close();
    }

    public static void menu(Agenda agenda, Scanner scanner){
        String nombre, telefono, email, entrada;
        int opc;

        do {
            System.out.println("------------------ MENU AGENDA ------------------");
            System.out.println("1.------------- Agregar contacto ---------------");
            System.out.println("2.-------------- Editar contacto ---------------");
            System.out.println("3.------------ Lista de contactos --------------");
            System.out.println("4.------------- Eliminar contacto --------------");
            System.out.println("5.-------------- Buscar contacto ---------------");
            System.out.println("6.----------- Salir de la aplicación -----------");
            System.out.println("----------------------------------------------------");
            System.out.println("Ingresa una opción: ");
            opc = scanner.nextInt();
            scanner.nextLine();

            switch (opc){
                case 1:
                    System.out.println("------------------ AGREGAR CONTACTO ------------------");
                    System.out.println("Ingrese el nombre del contacto:");
                    nombre = scanner.nextLine();
                    System.out.println("Ingrese el teléfono del contacto:");
                    telefono = scanner.nextLine();
                    System.out.println("Ingrese el email del contacto:");
                    email = scanner.nextLine();
                    agenda.addContacto(new Contacto(nombre, telefono, email));
                    break;
                case 2:
                    System.out.println("------------------ EDITAR CONTACTO ------------------");
                    System.out.println("Ingrese el nombre del contacto a editar: ");
                    nombre = scanner.nextLine();
                    agenda.editar(nombre);
                    break;
                case 3:
                    agenda.listar();
                    break;
                case 4:
                    System.out.println("------------------ ELIMINAR CONTACTO ------------------");
                    System.out.println("Ingrese nombre o teléfono del contacto a eliminar: ");
                    entrada = scanner.nextLine();
                    agenda.eliminar(entrada);
                    break;
                case 5:
                    System.out.println("------------------ BUSCAR CONTACTO ------------------");
                    System.out.println("Ingrese nombre o teléfono del contacto a buscar: ");
                    entrada = scanner.nextLine();
                    agenda.buscar(entrada);
                    break;
                case 6:
                    System.out.println("Saliendo de la aplicación...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opc != 6);
    }
}
