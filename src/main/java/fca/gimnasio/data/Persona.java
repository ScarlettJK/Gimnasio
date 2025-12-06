package fca.gimnasio.data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name= "Persona")

public class Persona {

    @Id
    @Column(name ="idPersona" )
    private int idPersona;

    @Column(name ="nombre" )
    private String nombre;

    @Column(name ="apellidoPaterno" )
    private String apellidoPaterno;

    @Column(name ="apellidoMaterno" )
    private String apellidoMaterno;

    @Column(name ="telefono" )
    private int telefono;

    @Column(name ="correo" )
    private String correo;

    @Column(name ="fechaNacimiento" )
    private LocalDate fechaNacimiento;



    //Getters y Setters

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }


    //Metodos

    public int calculoEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

}
