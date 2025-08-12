package com.example;

import java.time.LocalDate;

public class Biblioteca {
     private String titulo;
    private String autor;
    private int paginas;
    private String isbn;
    private LocalDate fechaPublicacion;
    private boolean disponible;

    public Biblioteca() {
        this.titulo = "Libro Ejemplo";
        this.autor = "Autor Desconocido";
        this.paginas = 100;
        this.isbn = "000-0000000000";
        this.fechaPublicacion = LocalDate.of(2000, 1, 1);
        this.disponible = true;
    }

    public Biblioteca(String titulo, String autor, int paginas, String isbn, LocalDate fechaPublicacion, boolean disponible) {
        setTitulo(titulo);
        setAutor(autor);
        setPaginas(paginas);
        setIsbn(isbn);
        setFechaPublicacion(fechaPublicacion);
        setDisponible(disponible);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título no puede ser vacío.");
        }
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Autor no puede ser vacío.");
        }
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas <= 0) {
            throw new IllegalArgumentException("Páginas debe ser mayor a 0.");
        }
        this.paginas = paginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN no puede ser vacío.");
        }
        this.isbn = isbn;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        if (fechaPublicacion == null || fechaPublicacion.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fecha publicación no puede ser futura.");
        }
        this.fechaPublicacion = fechaPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", paginas=" + paginas +
                ", isbn='" + isbn + '\'' +
                ", fechaPublicacion=" + fechaPublicacion +
                ", disponible=" + disponible +
                '}';
    }
}

