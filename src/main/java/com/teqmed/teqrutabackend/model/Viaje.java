package com.teqmed.teqrutabackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "viajes")
public class Viaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fecha;
    private String tipoVehiculo;
    private double odometro;
    private double latitud;
    private double longitud;
    private int costoEstimado;
    private String climaRuta;
    private String estado;

    public Viaje() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }

    public double getOdometro() { return odometro; }
    public void setOdometro(double odometro) { this.odometro = odometro; }

    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }

    public int getCostoEstimado() { return costoEstimado; }
    public void setCostoEstimado(int costoEstimado) { this.costoEstimado = costoEstimado; }

    public String getClimaRuta() { return climaRuta; }
    public void setClimaRuta(String climaRuta) { this.climaRuta = climaRuta; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}