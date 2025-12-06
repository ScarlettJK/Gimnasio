package fca.gimnasio.data;

import jakarta.persistence.*;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name= "Turno")

public class Turno {

    @Id
    @Column(name = "idTurno")
    private int idTurno;

    @Column (name = "turno")
    private String turno;

    @Column (name = "horaInicio")
    private LocalTime horaInicio;

    @Column (name = "horaFin")
    private LocalTime horaFin;

    @OneToMany(mappedBy = "turno")
    private List<Recepcionista> recepcionistas;



    //Getters y Setters

    public int  getIdTurno() {
        return idTurno;
    }

    public void setIdTurno(int idTurno) {
        this.idTurno = idTurno;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }



    //Metodos

    public String getDescripcionTurno() {
        return turno + "(" + horaInicio + " - " + horaFin + ")";
    }

}
