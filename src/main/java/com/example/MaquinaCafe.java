package com.example;

import java.time.LocalDate;

public class MaquinaCafe {
    private String origen;
    private double temperatura;
    private int tamano;
    private double precio;
    private int intensidad;
    private LocalDate fechaTostado;

    public MaquinaCafe() {
        this.origen = "Colombia";
        this.temperatura = 65.0;
        this.tamano = 250;
        this.precio = 5000;
        this.intensidad = 5;
        this.fechaTostado = LocalDate.of(2022, 1, 1);
    }

    public MaquinaCafe(String origen, double temperatura, int tamano, double precio, int intensidad, LocalDate fechaTostado) {
        setOrigen(origen);
        setTemperatura(temperatura);
        setTamano(tamano);
        setPrecio(precio);
        setIntensidad(intensidad);
        setFechaTostado(fechaTostado);
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        if (origen == null || origen.isBlank()) {
            throw new IllegalArgumentException("Origen no puede ser vacío.");
        }
        this.origen = origen;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        if (temperatura < 40 || temperatura > 100) {
            throw new IllegalArgumentException("Temperatura debe estar entre 40 y 100 grados.");
        }
        this.temperatura = temperatura;
    }

    public int getTamano() {
        return tamano;
    }

    public void setTamano(int tamano) {
        if (tamano <= 0 || tamano > 1000) {
            throw new IllegalArgumentException("Tamaño debe ser positivo y menor a 1000 ml.");
        }
        this.tamano = tamano;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0 || precio >= 10000) {
            throw new IllegalArgumentException("Precio debe ser mayor a 0 y menor a 10,000.");
        }
        this.precio = precio;
    }

    public int getIntensidad() {
        return intensidad;
    }

    public void setIntensidad(int intensidad) {
        if (intensidad < 1 || intensidad > 10) {
            throw new IllegalArgumentException("Intensidad debe estar entre 1 y 10.");
        }
        this.intensidad = intensidad;
    }

    public LocalDate getFechaTostado() {
        return fechaTostado;
    }

    public void setFechaTostado(LocalDate fechaTostado) {
        LocalDate minDate = LocalDate.of(2010, 1, 1);
        LocalDate today = LocalDate.now();
        if (fechaTostado == null || fechaTostado.isAfter(today) || fechaTostado.isBefore(minDate)) {
            throw new IllegalArgumentException("Fecha tostado no puede ser futura ni anterior a 2010.");
        }
        this.fechaTostado = fechaTostado;
    }

    @Override
    public String toString() {
        return "MaquinaCafe{" +
                "origen='" + origen + '\'' +
                ", temperatura=" + temperatura +
                ", tamano=" + tamano +
                ", precio=" + precio +
                ", intensidad=" + intensidad +
                ", fechaTostado=" + fechaTostado +
                '}';
    }
}
    
