package com.ricardoge.agendacontactos.modelo;

import java.util.*;

public class Agenda {
    protected List<Contacto> contactos;

    public Agenda(){
        contactos = new ArrayList<>();
    }

    public void addContacto(Contacto contacto){
        for (Contacto cont: contactos){
            if (contacto.getNombre().equals(cont.getNombre())){
                System.out.println("Ya existe un contacto con ese nombre.\n");
                return;
            } else if (contacto.getNumTelefono().equals(cont.getNumTelefono())){
                System.out.println("Ya existe un contacto con ese número de teléfono.\n");
                return;
            }
        }
        contactos.add(contacto);
        System.out.println("Contacto agregado exitosamente.\n");
    }

    public void buscar(String entrada){
        if (contactos.isEmpty()){
            System.out.println("No hay contactos en la agenda.\n");
            return;
        }

        boolean encontrado = false;
        for (Contacto contacto: contactos){
            if (entrada.equals(contacto.getNombre()) || entrada.equals(contacto.getNumTelefono())){
                System.out.println(contacto);
                encontrado = true;
            }
        }
        if (!encontrado){
            System.out.println("No se ha encontrado ningún contacto con: " + entrada + "\n");
        }
    }

    public void listar(){
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos en la agenda.");
            return;
        }

        // Listar de manera Ordenada por el nombre
        List<Contacto> copia = new ArrayList<>(contactos);
        Collections.sort(copia, Comparator.comparing(Contacto::getNombre, String.CASE_INSENSITIVE_ORDER));

        System.out.println("--------- CONTACTOS DE LA AGENDA ---------\n");
        for (Contacto contacto: copia){
            System.out.println(contacto);
        }
    }

    public void eliminar(String entrada){
        if (contactos.isEmpty()){
            System.out.println("No hay contactos en la agenda.");
            return;
        }

        boolean eliminado = false;
        var iterator = contactos.iterator();

        while (iterator.hasNext()){
            Contacto contacto = iterator.next();
            if (entrada.equals(contacto.getNombre()) || entrada.equals(contacto.getNumTelefono())){
                iterator.remove();
                eliminado = true;
                System.out.println("Contacto eliminado: \n" + contacto);
            }
        }

        if (!eliminado){
            System.out.println("No se ha encontrado ningún contacto con: " + entrada);
        }
    }

    public void editar(String nombre){
        Scanner scanner = new Scanner(System.in);
        if (contactos.isEmpty()){
            System.out.println("No hay contactos en la agenda.\n");
            return;
        }

        boolean encontrado = false;

        for (Contacto contacto: contactos){
            if (nombre.equals(contacto.getNombre())){
                encontrado = true;
                System.out.println("Ingrese una opción:");
                System.out.println("1.- Editar nombre.");
                System.out.println("2.- Editar teléfono.");
                System.out.println("3.- Editar email.");

                int opc = scanner.nextInt();
                scanner.nextLine();

                switch (opc){
                    case 1:
                        System.out.println("Ingrese el nuevo nombre: ");
                        String nuevoNombre = scanner.nextLine();
                        contacto.setNombre(nuevoNombre);
                        System.out.println("Contacto actualizado con éxito.");
                        break;
                    case 2:
                        System.out.println("Ingrese el nuevo número de teléfono: ");
                        String nuevoTelefono = scanner.nextLine();
                        contacto.setNumTelefono(nuevoTelefono);
                        System.out.println("Contacto actualizado con éxito.");
                        break;
                    case 3:
                        System.out.println("Ingrese el nuevo email: ");
                        String nuevoEmail = scanner.nextLine();
                        contacto.setEmail(nuevoEmail);
                        System.out.println("Contacto actualizado con éxito.");
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró un contacto con ese nombre.\n");
        }
    }

}
