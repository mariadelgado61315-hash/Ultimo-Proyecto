import java.time.LocalDateTime;

import clases.Recurso;
import clases.Usuario;

public class Main {

    public static void main(String[] args) {
        SistemaReserva sistemaReserva = new SistemaReserva();

        System.out.println("Ingresar un tipo invalido para usuario:");
        sistemaReserva.agregarUsuario("61310", "Elicer Escobar", "Ninguno");
        System.out.println("");
        sistemaReserva.agregarUsuario("61311", "Juanita Pérez", "Estudiante");
        sistemaReserva.agregarUsuario("51310", "Carlos Muñoz", "Profesor");
        sistemaReserva.agregarUsuario("41310", "Rosita", "Administrativo");

        sistemaReserva.agregarRecurso("1000", "Cancha sintética", "Ninguno");
        sistemaReserva.agregarRecurso("1001", "Cancha sintética", "Cancha");
        sistemaReserva.agregarRecurso("2000", "Sala de sistemas", "Sala");
        sistemaReserva.agregarRecurso("3000", "Laboratorio de química", "Laboratorio");
        
        sistemaReserva.mostrarUsuario("61311");
        sistemaReserva.mostrarRecurso("1001");

        Usuario usuarioReserva = sistemaReserva.getUsuario("61311");
        Recurso recursoReserva = sistemaReserva.getRecurso("2000");
        LocalDateTime fechaHoraReserva = LocalDateTime.of(2025, 11, 26, 18, 0, 0);

        sistemaReserva.agregarReserva("R000", usuarioReserva, recursoReserva, fechaHoraReserva);

        sistemaReserva.mostrarReserva("R000");
    }

}
