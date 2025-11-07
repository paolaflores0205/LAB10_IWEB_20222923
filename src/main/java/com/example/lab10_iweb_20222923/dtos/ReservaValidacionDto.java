package com.example.lab10_iweb_20222923.dtos;

import java.time.LocalDate;

public class ReservaValidacionDto {
    private int cupoDisponible;
    private LocalDate fechaEvento;

    public int getCupoDisponible() {
        return cupoDisponible;
    }

    public void setCupoDisponible(int cupoDisponible) {
        this.cupoDisponible = cupoDisponible;
    }

    public LocalDate getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(LocalDate fechaEvento) {
        this.fechaEvento = fechaEvento;
    }
}
