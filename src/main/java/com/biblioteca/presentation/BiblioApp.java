package com.biblioteca.presentation;
import com.biblioteca.model.Usuario;
import com.biblioteca.model.LibroFisico;
import com.biblioteca.model.Recurso;
import com.biblioteca.model.Revista;

import com.biblioteca.service.Catalogo;

public class BiblioApp {

    public static void main(String[] args) {

        Catalogo<Recurso> cat = new Catalogo<>();

        Recurso fisico1 = new LibroFisico(
                "1",
                "game of thrones",
                2011,
                "Mateo Díaz", "34567"
        );

        Recurso fisico2 = new LibroFisico(
                "2",
                "the knight 0f the seven kingdoms",
                2026,
                "Mateo Díez", "345567"
        );


        Recurso revista1 = new Revista(
                "3",
                "semana",
                2002,
                4, "norma"
        );

        Recurso revista2 = new Revista(
                "4",
                "soho",
                1997,
                78, "panamericana"
        );

        cat.agregarRecurso(fisico1);
        cat.agregarRecurso(fisico2);
        cat.agregarRecurso(revista1);
        cat.agregarRecurso(revista2);

        Usuario us1 = new Usuario(
                "1",
                "mateo gomez"
        );

        Usuario us2 = new Usuario(
                "2",
                "fino gonzales"
        );
        System.out.println("primer prestamo:");
        cat.prestarLibro("1", us1);
        System.out.println("segundo intento de prestamos sobre el mismo recurso:");
        cat.prestarLibro("1", us2);


        System.out.println("recursos ordenados por año de publicacion de forma descendente:");

        for (Object recurso :
                cat.ordenarPorAñoDescendente()) {

            System.out.println(recurso);}

        System.out.println("recursos disponibles para prestamo:");

        for (Object recurso :
                cat.listarDisponiblesParaPrestamo()) {

            System.out.println(recurso);}

    }



}