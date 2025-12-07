package org.example.cinetec.models;

import java.time.LocalDate;

public class PeliculaModel {

    private int idPelicula;
    private String tituloPelicula;
    private String descripcionPelicula;
    private String directorPelicula;
    private String productoraPelicula;
    private LocalDate fechaLanzamiento;
    private LocalDate fechaSalida;
    private String clasificacion;
    private Integer duracion;
    private String portada;
    private boolean activa = true;
    private int creadoPor;

    // ======== GETTERS & SETTERS ========
    public int getIdPelicula() { return idPelicula; }
    public void setIdPelicula(int idPelicula) { this.idPelicula = idPelicula; }
    public String getTituloPelicula() { return tituloPelicula; }
    public void setTituloPelicula(String tituloPelicula) { this.tituloPelicula = tituloPelicula; }
    public String getDescripcionPelicula() { return descripcionPelicula; }
    public void setDescripcionPelicula(String descripcionPelicula) { this.descripcionPelicula = descripcionPelicula; }
    public String getDirectorPelicula() { return directorPelicula; }
    public void setDirectorPelicula(String directorPelicula) { this.directorPelicula = directorPelicula; }
    public String getProductoraPelicula() { return productoraPelicula; }
    public void setProductoraPelicula(String productoraPelicula) { this.productoraPelicula = productoraPelicula; }
    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida; }
    public String getClasificacion() { return clasificacion; }
    public void setClasificacion(String clasificacion) { this.clasificacion = clasificacion; }
    public Integer getDuracion() { return duracion; }
    public void setDuracion(Integer duracion) { this.duracion = duracion; }
    public String getPortada() { return portada; }
    public void setPortada(String portada) { this.portada = portada; }
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }
    public int getCreadoPor() { return creadoPor; }
    public void setCreadoPor(int creadoPor) { this.creadoPor = creadoPor; }

    // ========== BUILDER ==========
    private PeliculaModel(Builder b) {
        this.idPelicula = b.idPelicula;
        this.tituloPelicula = b.tituloPelicula;
        this.descripcionPelicula = b.descripcionPelicula;
        this.directorPelicula = b.directorPelicula;
        this.productoraPelicula = b.productoraPelicula;
        this.fechaLanzamiento = b.fechaLanzamiento;
        this.fechaSalida = b.fechaSalida;
        this.clasificacion = b.clasificacion;
        this.duracion = b.duracion;
        this.portada = b.portada;
        this.activa = b.activa;
        this.creadoPor = b.creadoPor;
    }

    public static class Builder {
        private int idPelicula;
        private String tituloPelicula;
        private String descripcionPelicula;
        private String directorPelicula;
        private String productoraPelicula;
        private LocalDate fechaLanzamiento;
        private LocalDate fechaSalida;
        private String clasificacion;
        private Integer duracion;
        private String portada;
        private boolean activa = true;
        private int creadoPor;

        public Builder withIdPelicula(int id) { this.idPelicula = id; return this; }
        public Builder withTitulo(String t) { this.tituloPelicula = t; return this; }
        public Builder withDescripcion(String d) { this.descripcionPelicula = d; return this; }
        public Builder withDirector(String d) { this.directorPelicula = d; return this; }
        public Builder withProductora(String p) { this.productoraPelicula = p; return this; }
        public Builder withFechaLanzamiento(LocalDate f) { this.fechaLanzamiento = f; return this; }
        public Builder withFechaSalida(LocalDate f) { this.fechaSalida = f; return this; }
        public Builder withClasificacion(String c) { this.clasificacion = c; return this; }
        public Builder withDuracion(Integer d) { this.duracion = d; return this; }
        public Builder withPortada(String p) { this.portada = p; return this; }
        public Builder withActiva(boolean a) { this.activa = a; return this; }
        public Builder withCreadoPor(int c) { this.creadoPor = c; return this; }

        public PeliculaModel build() {
            return new PeliculaModel(this);
        }
    }
}
