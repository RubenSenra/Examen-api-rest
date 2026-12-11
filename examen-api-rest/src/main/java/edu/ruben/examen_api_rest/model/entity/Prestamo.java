package edu.ruben.examen_api_rest.model.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "prestamo")

public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private Integer dias;

    @ManyToOne
    private Usuario usuario;
    @ManyToOne
    private Usuario libUsuario;

    public Prestamo() {
    }

    public Prestamo(long id, LocalDate fecha, Integer dias, Usuario usuario, Usuario libUsuario) {
        this.id = id;
        this.fecha = fecha;
        this.dias = dias;
        this.usuario = usuario;
        this.libUsuario = libUsuario;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Integer getDias() {
        return dias;
    }

    public void setDias(Integer dias) {
        this.dias = dias;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Usuario getLibUsuario() {
        return libUsuario;
    }

    public void setLibUsuario(Usuario libUsuario) {
        this.libUsuario = libUsuario;
    }

}
