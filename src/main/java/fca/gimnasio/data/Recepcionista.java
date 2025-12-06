package fca.gimnasio.data;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name= "Recepcionista")


public class Recepcionista extends Persona implements RegistrarPersona, ConsultarPagos {

    @Id
    @Column(name ="idRecepcionista" )
    private int idRecepcionista;

    @ManyToOne
    @JoinColumn(name = "idTurno")
    private Turno turno;

    @ManyToMany(mappedBy = "recepcionistas")
    private List<RegistroDiario> registros;



    //Getters y Setters

    public int getIdRecepcionista() {
        return idRecepcionista;
    }

    public void setIdRecepcionista(int idRecepcionista) {
        this.idRecepcionista = idRecepcionista;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }



    //Metodos

    public void registrarCliente(Cliente cliente) {
        // Registrar un cliente nuevo
    }

    public void registrarAsistencia(Cliente cliente) {
        // Registrar asistencia de un cliente
    }

    public void registrarPago(Cliente cliente) {
        // Registrar el pago del cliente
    }


    //Registrar persona INTERFACE
    @Override
    public void registrarPersona(Persona persona) {
        // Registrar una persona general (cliente o recepcionista)
    }

    //Consultar pagos INTERFACE
    @Override
    public List<Pago> consultarPagos() {
        // El recepcionista puede ver pagos, pero no tiene pagos propios
        return List.of();
    }

}
