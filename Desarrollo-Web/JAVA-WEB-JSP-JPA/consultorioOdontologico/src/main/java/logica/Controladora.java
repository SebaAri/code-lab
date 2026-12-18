package logica;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import persistencia.ControladoraPersistencia;

public class Controladora {

    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    public void crearUsuario(String nombreUsuario, String contrasenia, String rol) {
        Usuario usu = new Usuario();
        usu.setNombreUsuario(nombreUsuario);
        usu.setContrasenia(contrasenia);
        usu.setRol(rol);
        
        controlPersis.crearUsuario(usu);
    }

    public void crearOdontologo(String dni, String nombre, String apellido, 
            String telefono, String direccion, String fechaNac, String especialidad) {

        Odontologo odonto = new Odontologo();

        odonto.setDni(dni);
        odonto.setNombre(nombre);
        odonto.setApellido(apellido);
        odonto.setTelefono(telefono);
        odonto.setDireccion(direccion);
        odonto.setEspecialidad(especialidad);

        // Parsear String a LocalDate
        try {
            LocalDate fecha = LocalDate.parse(fechaNac, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            odonto.setFechanac(fecha);  // usa el setter que acepta LocalDate
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La fecha de nacimiento no tiene un formato válido (yyyy-MM-dd).", e);
        }

        controlPersis.crearOdontologo(odonto);
    }

    public List<Usuario> getUsuarios() {
        return controlPersis.getUsuarios();
    }

    public void borrarUsuario(int id) {
        controlPersis.borrarUsuario(id);
    }

    public Usuario traerUsuario(int id) {
        return controlPersis.traerUsuario(id);
    }

    public void editarUsuario(Usuario usu) {
        controlPersis.editarUsuario(usu);
    }

    public boolean comprobarIngreso(String usuario, String contrasenia) {
        boolean ingreso = false;
        
        List<Usuario> listaUsuarios = controlPersis.getUsuarios();
        
        for (Usuario usu : listaUsuarios) {
            if (usu.getNombreUsuario().equals(usuario)) {
                if (usu.getContrasenia().equals(contrasenia)) {
                    ingreso = true;
                } else {
                    ingreso = false;
                }
            }
        }
        
        return ingreso;
    }

    public List<Odontologo> getOdontologos() {
        return controlPersis.getOdontologos();
    }

    public Odontologo traerOdontologo(int id) {
        return controlPersis.traerOdontologo(id);
    }

    public void editarOdontologo(Odontologo odDB) {
        controlPersis.editarOdontologo(odDB);
    }

    public void borrarOdontologo(int id) {
        controlPersis.borrarOdontologo(id);
    }

    public List<Paciente> getPacientes() {
        return controlPersis.getPacientes();
    }

    public Paciente traerPaciente(int id) {
        return controlPersis.traerPaciente(id);
    }

    public void editarPaciente(Paciente paciente) {
        controlPersis.editarPaciente(paciente);
    }

    public void crearPaciente(String dni, String nombre, String apellido, 
            String telefono, String direccion, String fechaNac) {

        Paciente paciente = new Paciente();

        paciente.setDni(dni);
        paciente.setNombre(nombre);
        paciente.setApellido(apellido);
        paciente.setTelefono(telefono);
        paciente.setDireccion(direccion);

        // Parsear String a LocalDate
        try {
            LocalDate fecha = LocalDate.parse(fechaNac, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            paciente.setFechanac(fecha);  // usa el setter que acepta LocalDate
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La fecha de nacimiento no tiene un formato válido (yyyy-MM-dd).", e);
        }

        controlPersis.crearPaciente(paciente);
    }

    public void borrarPaciente(int id) {
        controlPersis.borrarPaciente(id);
    }
}