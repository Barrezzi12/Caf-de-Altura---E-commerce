package com.umg.cafe.Entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

@Entity
public class Presentacion {
    @Id
    private String sku;

    private String nombrePresentacion;

    private BigDecimal precioActual;

    private Integer stockActual;

    @ManyToOne
    @JoinColumn(name = "cafe_id")
    private Cafe cafe;

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getNombrePresentacion() { return nombrePresentacion; }
    public void setNombrePresentacion(String nombrePresentacion) { this.nombrePresentacion = nombrePresentacion; }
    public BigDecimal getPrecioActual() { return precioActual; }
    public void setPrecioActual(BigDecimal precioActual) { this.precioActual = precioActual; }
    public Integer getStockActual() { return stockActual; }
    public void setStockActual(Integer stockActual) { this.stockActual = stockActual; }
    public Cafe getCafe() { return cafe; }
    public void setCafe(Cafe cafe) { this.cafe = cafe; }
}
