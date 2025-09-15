package com.ricardoge.agendacontactos.modelo;

public class Contacto {

    private String nombre;
    private String numTelefono;
    private String email;

    public Contacto(){}

    public Contacto(String nombre, String numTelefono, String email){
        this.nombre = nombre;
        this.numTelefono = numTelefono;
        this.email = email;
    }

    public String getNombre(){
        return nombre;
    }

    public String getNumTelefono(){
        return numTelefono;
    }

    public String getEmail(){
        return email;
    }

    @Override
    public String toString() {
        return "Contacto: \n" +
                "Nombre: " + nombre +
                "Número: " + numTelefono +
                "email: " + email;
    }
}
