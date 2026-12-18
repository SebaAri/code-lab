
package logica;

import java.time.LocalDate;
import javax.persistence.Entity;
@Entity
public class Responsable extends Persona {
   /* private int id_responsable;*/
    private String tipo_responsabilidad;

    public Responsable() {
    }

    public Responsable(String tipo_responsabilidad, int id, String dni, String nombre, String apellido, String telefono, String direccion, LocalDate fecha_nacim) {
        super(id, dni, nombre, apellido, telefono, direccion, fecha_nacim);
        this.tipo_responsabilidad = tipo_responsabilidad;
    }





    public String getTipo_responsabilidad() {
        return tipo_responsabilidad;
    }

    public void setTipo_responsabilidad(String tipo_responsabilidad) {
        this.tipo_responsabilidad = tipo_responsabilidad;
    }
    
    
}
