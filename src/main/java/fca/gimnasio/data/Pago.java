package fca.gimnasio.data;

import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
@Table(name= "Pago")

public class Pago {

    @Id
    @Column(name = "idPago")
    private int idpago;

    @Column(name = "fechaPago")
    private LocalDate fechapago;

    @Column(name = "monto")
    private double monto;

    @Column(name = "fechaInicio")
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;

    @ManyToOne
    @JoinColumn(name = "idCliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "idRegistro")
    private RegistroDiario registroDiario;


    //Getters y Setters

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }


    //Metodos

    public boolean vigencia(LocalDate fecha) {
        return !fecha.isBefore(fechaInicio) && !fecha.isAfter(fechaFin);
    }

}


