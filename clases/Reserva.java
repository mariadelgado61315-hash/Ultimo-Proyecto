package clases;

import java.time.LocalDateTime;

public class Reserva {
    
    private String identificacion;
    private Usuario usuario;
    private Recurso recurso;
    private LocalDateTime fechaHora;

    public Reserva(String identificacion, Usuario usuario, Recurso recurso, LocalDateTime fechaHora) {
        this.identificacion = identificacion;
        this.usuario = usuario;
        this.recurso = recurso;
        this.fechaHora = fechaHora;    
    }

    public String getIdentificacion() {
        return this.identificacion; 
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public Recurso getRecurso() {
        return this.recurso;
    }

    public LocalDateTime getFechaHora() {
        return this.fechaHora;
    }

}