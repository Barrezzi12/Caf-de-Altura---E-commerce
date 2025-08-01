package com.umg.cafe.Entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

@Entity
public class Cafe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cafeId;

    private String nombreCafe;

    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private CategoriaProducto categoria;

    public Integer getCafeId() { return cafeId; }
    public void setCafeId(Integer cafeId) { this.cafeId = cafeId; }
    public String getNombreCafe() { return nombreCafe; }
    public void setNombreCafe(String nombreCafe) { this.nombreCafe = nombreCafe; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public CategoriaProducto getCategoria() { return categoria; }
    public void setCategoria(CategoriaProducto categoria) { this.categoria = categoria; }
}
