package com.biblioteca.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;


public abstract class Recurso  {
    private static final Logger logger =
            LoggerFactory.getLogger(Recurso.class);

    protected String id;
    protected String titulo;
    protected int añodepublicacion;
    protected boolean estadodedisponibilidad;


    public Recurso(String id, String titulo, int añodepublicacion) {

        this.id = id;
        this.titulo = titulo;
        this.añodepublicacion = añodepublicacion;

        this.estadodedisponibilidad = true;

    }

    public abstract String getTipoRecurso();



    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Recurso)) {
            return false;
        }

        Recurso recurso = (Recurso) obj;

        return Objects.equals(this.id, recurso.id);
    }

    @Override
    public int hashCode() {

        return Objects.hash(id);
    }


    @Override
    public String toString() {

        return "Recurso{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", año de publicacion='" + añodepublicacion + '\'' +
                ", estado de disponibilidad='" + estadodedisponibilidad + '\'' +
                ", tipo=" + getTipoRecurso() +
                '}';
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAñodepublicacion() {
        return añodepublicacion;
    }

    public Boolean getEstadodedisponibilidad() {
        return estadodedisponibilidad;
    }

    public void setEstadodedisponibilidad(boolean estadodedisponibilidad) {
        this.estadodedisponibilidad = estadodedisponibilidad;
    }


}