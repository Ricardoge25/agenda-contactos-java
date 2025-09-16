package com.ricardoge.agendacontactos.modelo;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    protected List<Contacto> contactos;

    public Agenda(){
        contactos = new ArrayList<>();
    }

    public void addContacto(Contacto contacto){
        for (Contacto cont: contactos){
            if (contacto.getNombre().equals(cont.getNombre())){
                System.out.println("Ya existe un contacto con ese nombre.");
                return;
            } else if (contacto.getNumTelefono().equals(cont.getNumTelefono())){
                System.out.println("Ya existe un contacto con ese número de teléfono.");
                return;
            }
        }
        contactos.add(contacto);
        System.out.println("Contacto agregado exitosamente");
    }

    public void buscar(String entrada){
        if (contactos.isEmpty()){
            System.out.println("No hay contactos en la agenda.");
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
            System.out.println("No se ha encontrado ningún contacto con: " + entrada);
        }
    }

    public void listar(){
        if (!contactos.isEmpty()){
            for (Contacto contacto: contactos){
                System.out.println(contacto);
            }
        } else {
            System.out.println("No hay contactos en la agenda.");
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
                System.out.println("Contacto eliminado: " + contacto);
            }
        }

        if (!eliminado){
            System.out.println("No se ha encontrado ningún contacto con: " + entrada);
        }
    }
}
