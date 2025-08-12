package com.example;

import java.time.LocalDate;

public class MaquinaMecatos {
     private String marca;
    private String tipoSnack;
    private double precio;
    private double peso;
    private LocalDate caducidad;
    private boolean esSaludable;

    public MaquinaMecatos() {
        this.marca = "SnackDelight";
        this.tipoSnack = "papas";
        this.precio = 2500;
        this.peso = 100;
        this.caducidad = LocalDate.now().plusMonths(6);
        this.esSaludable = false;
    }

    public MaquinaMecatos(String marca, String tipoSnack, double precio, double peso, LocalDate caducidad, boolean esSaludable) {
        setMarca(marca);
        setTipoSnack(tipoSnack);
        setPrecio(precio);
        setPeso(peso);
        setCaducidad(caducidad);
        setEsSaludable(esSaludable);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("Marca no puede ser vacía.");
        }
        this.marca = marca;
    }

    public String getTipoSnack() {
        return tipoSnack;
    }

    public void setTipoSnack(String tipoSnack) {
        if (tipoSnack == null || tipoSnack.isBlank()) {
            throw new IllegalArgumentException("Tipo snack no puede ser vacío.");
        }
        this.tipoSnack = tipoSnack;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0 || precio > 10000) {
            throw new IllegalArgumentException("Precio debe ser mayor a 0 y menor a 10,000.");
        }
        this.precio = precio;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0 || peso > 5000) {
            throw new IllegalArgumentException("Peso debe ser positivo y menor a 5000 gramos.");
        }
        this.peso = peso;
    }

    public LocalDate getCaducidad() {
        return caducidad;
    }

    public void setCaducidad(LocalDate caducidad) {
        if (caducidad == null || caducidad.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Caducidad debe ser una fecha futura.");
        }
        this.caducidad = caducidad;
    }

    public boolean isEsSaludable() {
        return esSaludable;
    }

    public void setEsSaludable(boolean esSaludable) {
        this.esSaludable = esSaludable;
    }

    @Override
    public String toString() {
        return "MaquinaMecatos{" +
                "marca='" + marca + '\'' +
                ", tipoSnack='" + tipoSnack + '\'' +
                ", precio=" + precio +
                ", peso=" + peso +
                ", caducidad=" + caducidad +
                ", esSaludable=" + esSaludable +
                '}';
    }
}
    
