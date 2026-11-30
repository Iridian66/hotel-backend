
package com.tecnm.merida.hotel_backend.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservaciones_habitaciones")
public class ReservacionHabitacion {

    @EmbeddedId
    private ReservacionHabitacionPK id;

    @Column(name = "noches")
    private Integer noches;

    @Column(name = "total")
    private Double total;

    @Column(name = "estado")
    private Boolean estado;

    @ManyToOne
    @MapsId("idReservacion")
    @JoinColumn(name = "id_reservacion")
    private Reservacion reservacion;

    @ManyToOne
    @MapsId("idHabitacion")
    @JoinColumn(name = "id_habitacion")
    private Habitacion habitacion;

    public ReservacionHabitacionPK getId() {
        return id;
    }

    public void setId(ReservacionHabitacionPK id) {
        this.id = id;
    }

    public Integer getNoches() {
        return noches;
    }

    public void setNoches(Integer noches) {
        this.noches = noches;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Reservacion getReservacion() {
        return reservacion;
    }

    public void setReservacion(Reservacion reservacion) {
        this.reservacion = reservacion;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }
}
