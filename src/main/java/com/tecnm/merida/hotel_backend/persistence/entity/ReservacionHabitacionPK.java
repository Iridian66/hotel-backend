
package com.tecnm.merida.hotel_backend.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReservacionHabitacionPK implements Serializable {

    @Column(name = "id_reservacion")
    private Integer idReservacion;

    @Column(name = "id_habitacion")
    private Integer idHabitacion;

    public Integer getIdReservacion() {
        return idReservacion;
    }

    public void setIdReservacion(Integer idReservacion) {
        this.idReservacion = idReservacion;
    }

    public Integer getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(Integer idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (!(o instanceof ReservacionHabitacionPK)) {
            return false;
        }

        ReservacionHabitacionPK that = (ReservacionHabitacionPK) o;

        return Objects.equals(idReservacion, that.idReservacion)
                && Objects.equals(idHabitacion, that.idHabitacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReservacion, idHabitacion);
    }
}
