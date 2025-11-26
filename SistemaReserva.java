import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;

import clases.Recurso;
import clases.Reserva;
import clases.Usuario;

public class SistemaReserva {

    List<Usuario> usuarios;
    List<Recurso> recursos;
    List<Reserva> reservas;

    public SistemaReserva(){
        this.usuarios = new ArrayList<Usuario>();
        this.recursos = new ArrayList<Recurso>();
        this.reservas = new ArrayList<Reserva>();
    }

    public boolean agregarUsuario(String identificacion, String nombre, String tipo) {
        boolean bandera = false;

        Usuario usuario = new Usuario(identificacion, nombre, tipo);

        if (usuario.getTipo() != null) {
            usuarios.add(usuario);
            bandera = true;
        }

        return bandera;
    }

    public Usuario getUsuario(String identificacion) {
        Usuario usuarioEncontrado = null;

        for (Usuario usuario : usuarios) {
            if (usuario.getIdentificacion().equals(identificacion)) {
                usuarioEncontrado = usuario;
            }
        }   

        return usuarioEncontrado;
    }

    public void mostrarUsuario(String identificacion) {
        String respuesta = "Usuario no encontrado";

        Usuario usuarioEncontrado = getUsuario(identificacion);

        if (usuarioEncontrado != null) {
            respuesta = usuarioEncontrado.toString();
        }

        System.out.println(respuesta);
    }

    public boolean agregarRecurso(String identificacion, String nombre, String tipo) {
        boolean bandera = false;

        Recurso recurso = new Recurso(identificacion, nombre, tipo);

        if (recurso.getTipo() != null) {
            recursos.add(recurso);
            bandera = true;
        }

        return bandera;
    }

    public Recurso getRecurso(String identificacion) {
        Recurso recursoEncontrado = null;

        for (Recurso recurso : recursos) {
            if (recurso.getIdentificacion().equals(identificacion)) {
                recursoEncontrado = recurso;
            }
        }   

        return recursoEncontrado;
    }

    public void mostrarRecurso(String identificacion) {
        String respuesta = "Recurso no encontrado";

        Recurso recursoEncontrado = getRecurso(identificacion);

        if (recursoEncontrado != null) {
            respuesta = recursoEncontrado.toString();
        }

        System.out.println(respuesta);
    }

    public boolean agregarReserva(String identificacion, Usuario usuario, Recurso recurso, LocalDateTime fechaHora) {
        boolean bandera = false;

        Reserva reserva = new Reserva(identificacion, usuario, recurso, fechaHora);

        if (usuario.getTipo() != null && recurso.getTipo() != null) {
            reservas.add(reserva);
            bandera = true;
        }

        return bandera;
    }

    public Reserva getReserva(String identificacion) {
        Reserva reservaEncontrada = null;

        for (Reserva reserva : reservas) {
            if (reserva.getIdentificacion().equals(identificacion)) {
                reservaEncontrada = reserva;
            }
        }   

        return reservaEncontrada;
    }

    public void mostrarReserva(String identificacion) {
        String respuesta = "Reserva no encontrada";
        
        Reserva reservaEncontrada = getReserva(identificacion);
        
        if (reservaEncontrada != null) {
            respuesta = "Reserva:\n  Identificacion: " + reservaEncontrada.getIdentificacion() + "\n  Fecha y hora: " + reservaEncontrada.getFechaHora().toString() + "\n" + reservaEncontrada.getUsuario().toString() + "\n" + reservaEncontrada.getRecurso().toString();
        }

        System.out.println(respuesta);
    }

}