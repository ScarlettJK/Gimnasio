package fca.gimnasio.data;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name= "Asistencia")

public class Asistencia {

    @Id
    @Column(name = "idAsistencia")
    private int idAsistencia;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "horaLlegada")
    private LocalTime horaLlegada;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "idRegistro")
    private RegistroDiario registroDiario;



    //Getters y Setters

    public LocalDate getFecha(){
        return fecha;
    }

    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public LocalTime getHoraLlegada(){
        return horaLlegada;
    }

    public void setHoraLlegada(LocalTime horaLlegada){
        this.horaLlegada = horaLlegada;
    }



}
