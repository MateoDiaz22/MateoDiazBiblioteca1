package com.biblioteca.model;

import java.util.Objects;

public class Usuario {
    private String id;
    private String nombre;


    public Usuario(String id,
                   String nombre) {
        this.id = id;
        this.nombre = nombre;
    }



    @Override
    public String toString() {

        return "Usuario{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Usuario)) {
            return false;
        }

        Usuario usuario = (Usuario) obj;

        return Objects.equals(this.id, usuario.id);
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public int hashCode() {

        return Objects.hash(id);
    }
}
