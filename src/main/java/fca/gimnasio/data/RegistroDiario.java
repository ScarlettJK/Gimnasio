package fca.gimnasio.data;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;


@Entity
@Table(name= "RegistroDiario")

public class RegistroDiario {

    @Id
    @Column(name = "idRegistro")
    private int idRegistro;

    @Column(name = "fecha")
    private LocalDate fecha;

    @ManyToMany(mappedBy = "registroDiario")
    private List<Recepcionista> recepcionistas;

    @OneToMany(mappedBy = "registroDiario")
    private List<Asistencia> asistencias;

    @OneToMany(mappedBy = "registroDiario")
    private List<Pago> pagos;


    //Metodos
    public List<Recepcionista> consultarRecepcionistas() {
        return recepcionistas;
    }

    public List<Asistencia> consultarAsistencias() {
        return asistencias;
    }

    public List<Pago> consultarPagos() {
        return pagos;
    }

}
