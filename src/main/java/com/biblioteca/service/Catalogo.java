package com.biblioteca.service;

import com.biblioteca.exception.GeneralException;
import com.biblioteca.exception.CodigoInexistenteException;
import com.biblioteca.model.LibroFisico;
import com.biblioteca.model.Recurso;
import com.biblioteca.model.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.biblioteca.model.Revista;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;



public class Catalogo<T extends Recurso> {
    private static final Logger logger =
            LoggerFactory.getLogger(Catalogo.class);

    private Set<T> recursos;

    public Catalogo() {

        this.recursos = new HashSet<>();
    }

    public void agregarRecurso(T recurso) {

        try {

            if (recurso == null) {

                throw new GeneralException(
                        "El recurso no puede ser null"
                );
            }
            logger.info("{}:{}, agregad@ exitosamente",
                    recurso.getTipoRecurso(),
                    recurso.getTitulo());
            recursos.add(recurso);

        } catch (GeneralException e) {

            System.out.println(e.getMessage());
        }
    }

    public void eliminarRecurso(T recurso) {

        try {

            if (recurso == null) {
                throw new GeneralException(
                        "El recurso no puede ser null"
                );
            }

            if (!recursos.contains(recurso)) {
                throw new GeneralException(
                        "El recurso no existe en el catálogo"
                );
            }

            recursos.remove(recurso);

        } catch (GeneralException e) {
            System.out.println(e.getMessage());
        }
    }

    public T buscarPorCodigo(String id) {

        try {

            for (T recurso : recursos) {

                if (recurso.getId().equalsIgnoreCase(id)) {
                    logger.info("recurso por id encontrado exitosamente");

                    return recurso;
                }
            }

            throw new CodigoInexistenteException(
                    "No existe un recurso con ese código"
            );

        } catch (CodigoInexistenteException e) {

            System.out.println(e.getMessage());
        }

        return null;
    }


    public List<T> listarDisponiblesParaPrestamo() {

        List<T> disponibles = new ArrayList<>();

        try {

            for (T recurso : recursos) {

                if (recurso.getEstadodedisponibilidad()) {
                    disponibles.add(recurso);
                }
            }

            if (disponibles.isEmpty()) {
                throw new GeneralException(
                        "No hay recursos disponibles para préstamo"
                );
            }

        } catch (GeneralException e) {
            System.out.println(e.getMessage());
        }

        return disponibles;
    }


    public List<T> ordenarPorAñoDescendente() {

        List<T> lista = new ArrayList<>(recursos);

        lista.sort(new Comparator<T>() {

            @Override
            public int compare(T r1, T r2) {

                if (r1.getAñodepublicacion()
                        != r2.getAñodepublicacion()) {
                }

                return r2.getAñodepublicacion()
                        - r1.getAñodepublicacion();
            }
        });

        return lista;
    }


    public void prestarLibro(String id, Usuario usuario) {

        T recurso = buscarPorCodigo(id);

        if (recurso instanceof LibroFisico) {

            LibroFisico libro = (LibroFisico) recurso;

            if (libro.getEstadodedisponibilidad()) {

                libro.prestar(usuario);

                logger.info(
                        "el libro {} fue prestado al usuario: {}",
                        libro.getTitulo(),
                        usuario.getNombre()
                );

            } else {

                libro.prestar(usuario);
            }
        }
    }

    public void devolverLibro(String id) {

        try {

            T recurso = buscarPorCodigo(id);

            if (recurso == null) {

                throw new GeneralException(
                        "No se encontró el recurso"
                );
            }

            if (recurso instanceof LibroFisico) {

                LibroFisico libro =
                        (LibroFisico) recurso;

                libro.devolver();
            }
            logger.info("el libro {} fue devuelto exitosamente", recurso.getTitulo());

        } catch (GeneralException e) {

            System.out.println(e.getMessage());
        }
    }

    public void prestarRevista(String id, Usuario usuario) {

        T recurso = buscarPorCodigo(id);

        if (recurso instanceof Revista) {

            Revista revista = (Revista) recurso;

            if (revista.getEstadodedisponibilidad()) {

                revista.prestar(usuario);

                logger.info(
                        "la revista {} fue prestado al usuario: {}",
                        revista.getTitulo(),
                        usuario.getNombre()
                );

            } else {

                revista.prestar(usuario);
            }
        }
    }

    public void devolverRevista(String id) {

        try {

            T recurso = buscarPorCodigo(id);

            if (recurso == null) {

                throw new GeneralException(
                        "No se encontró el recurso"
                );
            }

            if (recurso instanceof Revista) {

                Revista revista =
                        (Revista) recurso;

                revista.devolver();
            }
            logger.info("la revista {} fue devuelta exitosamente", recurso.getTitulo());

        } catch (GeneralException e) {

            System.out.println(e.getMessage());
        }
    }






}