package logica;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Persona implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)  
    private int id;

    private String dni;
    private String nombre;
    private String apellido;
    private String telefono;
    private String direccion;

    private LocalDate fecha_nacim;

    public Persona() {
        // constructor vacío obligatorio para JPA
    }

    public Persona(int id, String dni, String nombre, String apellido, 
                   String telefono, String direccion, LocalDate fecha_nacim) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.direccion = direccion;
        this.fecha_nacim = fecha_nacim;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFecha_nacim() {
        return fecha_nacim;
    }

    public void setFecha_nacim(LocalDate fecha_nacim) {
        this.fecha_nacim = fecha_nacim;
    }

    // Setter alternativo que acepta Date (por compatibilidad)
    public void setFechanac(java.util.Date fecha) {
        if (fecha != null) {
            this.fecha_nacim = fecha.toInstant()
                .atZone(java.time.ZoneId.systemDefault())
                .toLocalDate();
        }
    }

    // Setter que acepta LocalDate
    public void setFechanac(LocalDate fecha) {
        this.fecha_nacim = fecha;
    }
}