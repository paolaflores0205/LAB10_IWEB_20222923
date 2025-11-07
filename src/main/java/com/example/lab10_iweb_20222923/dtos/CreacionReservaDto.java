package com.example.lab10_iweb_20222923.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CreacionReservaDto {
    private int idUsuario, idTicketTipo, cantidad, idEvento;
    private LocalDateTime agregadoEn;

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdTicketTipo() {
        return idTicketTipo;
    }

    public void setIdTicketTipo(int idTicketTipo) {
        this.idTicketTipo = idTicketTipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getAgregadoEn() {
        return agregadoEn;
    }

    public void setAgregadoEn(LocalDateTime agregadoEn) {
        this.agregadoEn = agregadoEn;
    }
}
