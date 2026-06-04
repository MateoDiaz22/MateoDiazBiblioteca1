package com.biblioteca.model;

import com.biblioteca.exception.GeneralException;
import com.biblioteca.exception.RecursoYaPrestadoException;

public class Revista extends Recurso {

    private int numeroedicion;
    private String editorial;
    private Usuario usuarioPrestado;

    public Revista(String id,
                   String titulo,
                   int añodepublicacion,
                   int numeroedicion, String editorial) {

        super(id, titulo, añodepublicacion);
        this.numeroedicion = numeroedicion;
        this.editorial = editorial;
    }

    @Override
    public String getTipoRecurso() {
        return "REVISTA";
    }

    @Override
    public String toString() {

        return "Recurso{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", año de publicacion='" + añodepublicacion + '\'' +
                ", estado de disponibilidad='" + estadodedisponibilidad + '\'' +
                ", numero de edicion='" + numeroedicion + '\'' +
                ", editorial='" + editorial + '\'' +
                ", tipo=" + getTipoRecurso() +
                '}';
    }

    public void prestar(Usuario usuario) {
        try {
            if (!estadodedisponibilidad) {
                throw new RecursoYaPrestadoException(
                        "La revista ya está prestada"
                );
            }

            if (usuario == null) {
                throw new GeneralException("El usuario no puede ser null");
            }

            usuarioPrestado = usuario;
            estadodedisponibilidad = false;

        }catch (RecursoYaPrestadoException e) {
            System.out.println(e.getMessage());
        }catch (GeneralException e) {
            System.out.println(e.getMessage());
        }
    }

    public void devolver() {
        try {
            if (estadodedisponibilidad) {
                throw new GeneralException(
                        "La revista no esta prestada"
                );
            }

            usuarioPrestado = null;
            estadodedisponibilidad = true;

        }catch (GeneralException e) {
            System.out.println(e.getMessage());
        }



    }
}
