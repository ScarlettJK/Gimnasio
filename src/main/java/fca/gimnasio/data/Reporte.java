package fca.gimnasio.data;

import java.util.ArrayList;
import java.util.List;

public class Reporte {

    private List<Cliente> clientes;
    private List<Pago> pagos;
    private List<RegistroDiario> registrosDiarios;

    public Reporte() {
        this.clientes = new ArrayList<>();
        this.pagos = new ArrayList<>();
        this.registrosDiarios = new ArrayList<>();
    }

    //Metodos

    public Reporte generarReporteAsistencias(Cliente cliente) {
        Reporte reporte = new Reporte();
        // Lógica futura aquí
        return reporte;
    }

    public Reporte generarReportePagos(Cliente cliente) {
        Reporte reporte = new Reporte();
        // Lógica futura aquí
        return reporte;
    }

    public Reporte generarReporteGeneral() {
        Reporte reporte = new Reporte();
        reporte.clientes.addAll(this.clientes);
        reporte.pagos.addAll(this.pagos);
        reporte.registrosDiarios.addAll(this.registrosDiarios);
        return reporte;
    }

}
