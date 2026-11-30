package com.tecnm.merida.hotel_backend.persistence.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "habitaciones")
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_habitacion")
    private Integer idHabitacion;

    private String nombre;

    @Column(name = "disponibilidad", nullable = false)
    private Integer disponibilidad;

    @Column(name = "id_tipo_habitacion")
    private Integer idTipoHabitacion;

    @Column(name = "numero_habitacion")
    private String numeroHabitacion;

    @Column(name = "precio_noche")
    private Double precioNoche;

    @Column(name = "capacidad_personas")
    private Integer capacidadPersonas;

    private Boolean estado;

    @ManyToOne
    @JoinColumn(name = "id_tipo_habitacion", insertable = false, updatable = false)
    private TipoHabitacion tipoHabitacion;

    @OneToMany(mappedBy = "habitacion")
    private List<ReservacionHabitacion> reservacionHabitaciones;

    public Integer getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(Integer idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getIdTipoHabitacion() {
        return idTipoHabitacion;
    }

    public void setIdTipoHabitacion(Integer idTipoHabitacion) {
        this.idTipoHabitacion = idTipoHabitacion;
    }

    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(String numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public Double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(Double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public Integer getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(Integer capacidadPersonas) {
        this.capacidadPersonas = capacidadPersonas;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public TipoHabitacion getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(TipoHabitacion tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public List<ReservacionHabitacion> getReservacionHabitaciones() {
        return reservacionHabitaciones;
    }

    public void setReservacionHabitaciones(List<ReservacionHabitacion> reservacionHabitaciones) {
        this.reservacionHabitaciones = reservacionHabitaciones;
    }
    public Integer getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(Integer disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
}
