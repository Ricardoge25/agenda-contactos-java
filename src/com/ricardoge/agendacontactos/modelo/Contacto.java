package com.ricardoge.agendacontactos.modelo;

public class Contacto {

    private String nombre;
    private String numTelefono;
    private String email;

    public Contacto(){}

    public Contacto(String nombre, String numTelefono, String email){
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (numTelefono == null || numTelefono.isBlank()){
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }
        this.nombre = nombre;
        this.numTelefono = numTelefono;
        this.email = email;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getNumTelefono(){
        return numTelefono;
    }

    public void setNumTelefono(String numTelefono){
        this.numTelefono = numTelefono;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    @Override
    public String toString() {
        return "--------- CONTACTO ---------\n" +
                "Nombre\t: " + nombre + "\n" +
                "Teléfono\t: " + numTelefono + "\n" +
                "Email\t: " + email + "\n";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Contacto)) return false;
        Contacto otro = (Contacto) obj;
        return this.numTelefono.equals(otro.numTelefono);
    }

    @Override
    public int hashCode() {
        return numTelefono.hashCode();
    }
}
