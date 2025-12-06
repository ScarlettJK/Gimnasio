package fca.gimnasio.data;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name= "Cliente")


public class Cliente extends Persona implements ConsultarPagos {

    @Id
    @Column(name ="idCliente" )
    private int idCliente;

    @OneToMany(mappedBy = "cliente")
    private List<Pago> pagos;




    //Getters y Setters

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }


    //Consultar pagos INTERFACE
    @Override
    public List<Pago> consultarPagos() {
        return pagos;
    }

}
