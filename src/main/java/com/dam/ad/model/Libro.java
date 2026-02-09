package com.dam.ad.model;

public class Libro {

    private Integer id;
    private String titulo;
    private String isbn;
    private Integer anio;
    private boolean disponible;

   // Constructor cuando viene de BD
public Libro(Integer id, String titulo, String isbn, Integer anio, boolean disponible) {
    this.id = id;
    this.titulo = titulo;
    this.isbn = isbn;
    this.anio = anio;
    this.disponible = disponible;
}


    // Constructor para INSERT (sin id)
    public Libro(String titulo, String isbn, Integer anio, boolean disponible) {
        this(null, titulo, isbn, anio, disponible);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public Integer getAnio() { return anio; }
    public boolean isDisponible() { return disponible; }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", isbn='" + isbn + '\'' +
                ", anio=" + anio +
                ", disponible=" + disponible +
                '}';
    }
}

