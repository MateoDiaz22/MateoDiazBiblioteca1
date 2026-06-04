package com.biblioteca.model;

import com.biblioteca.exception.GeneralException;
import com.biblioteca.exception.RecursoYaPrestadoException;
import com.biblioteca.model.Usuario;

public class LibroFisico extends Recurso {

    private String autor;
    private String ISBN;
    private Usuario usuarioPrestado;

    public LibroFisico(String id,
                       String titulo,
                       int añodepublicacion,
                       String autor, String ISBN) {

        super(id, titulo, añodepublicacion);
        this.autor = autor;
        this.ISBN = ISBN;
    }

    @Override
    public String getTipoRecurso() {
        return "LIBRO FISICO";
    }

    @Override
    public String toString() {

        return "Recurso{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", año de publicacion='" + añodepublicacion + '\'' +
                ", estado de disponibilidad='" + estadodedisponibilidad + '\'' +
                ", autor ='" + autor + '\'' +
                ", ISBN='" + ISBN + '\'' +
                ", tipo=" + getTipoRecurso() +
                '}';
    }

    public void prestar(Usuario usuario) {
        try {
            if (!estadodedisponibilidad) {
                throw new RecursoYaPrestadoException(
                        "El libro ya está prestado"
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
                        "El libro no está prestado"
                );
            }

            usuarioPrestado = null;
            estadodedisponibilidad = true;

        }catch (GeneralException e) {
            System.out.println(e.getMessage());
        }



    }


}

