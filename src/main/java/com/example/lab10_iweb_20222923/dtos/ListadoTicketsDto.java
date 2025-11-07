package com.example.lab10_iweb_20222923.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ListadoTicketsDto {
    private String titloEvento, descripcionEvento, lugarEvento, nombreTocket;
    private LocalDate fechaEvento;
    private double precio;
    private int cupoDisponible;

    private int idTicket;

    public int getIdTicket() {
        return idTicket;
    }

    public void setIdTicket(int idTicket) {
        this.idTicket = idTicket;
    }

    public String getTitloEvento() {
        return titloEvento;
    }

    public void setTitloEvento(String titloEvento) {
        this.titloEvento = titloEvento;
    }

    public String getDescripcionEvento() {
        return descripcionEvento;
    }

    public void setDescripcionEvento(String descripcionEvento) {
        this.descripcionEvento = descripcionEvento;
    }

    public String getLugarEvento() {
        return lugarEvento;
    }

    public void setLugarEvento(String lugarEvento) {
        this.lugarEvento = lugarEvento;
    }

    public String getNombreTocket() {
        return nombreTocket;
    }

    public void setNombreTocket(String nombreTocket) {
        this.nombreTocket = nombreTocket;
    }

    public LocalDate getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(LocalDate fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCupoDisponible() {
        return cupoDisponible;
    }

    public void setCupoDisponible(int cupoDisponible) {
        this.cupoDisponible = cupoDisponible;
    }
}
