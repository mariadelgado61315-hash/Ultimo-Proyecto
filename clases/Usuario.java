package clases;

import java.util.ArrayList;
import java.util.List;

import clases.padres.Entidad;

public class Usuario extends Entidad {

    private String tipo;

    public Usuario(String idetificacion, String nombre, String tipo){
        super(idetificacion, nombre);
        setTipo(tipo);
    }

    public void setTipo(String tipo) {
        //Los varlores permitidos son: Estudiante, Profesor, Administrativo
        List<String> tiposPermitdos = new ArrayList<>();
        tiposPermitdos.add("Estudiante");
        tiposPermitdos.add("Profesor");
        tiposPermitdos.add("Administrativo");

        boolean bandera = false; 
        for (String tipoPermitdo : tiposPermitdos) {
            if (tipo.toLowerCase().equals(tipoPermitdo.toLowerCase())) {
                tipo = tipoPermitdo;
                bandera = true;
            }
        }

        if (bandera) {
            this.tipo =  tipo;
        } else {
            System.out.println("Tipo invalido: Los varlores permitidos son: Estudiante, Profesor, Administrativo");
        }
    }

    public String getTipo() {
        return this.tipo; 
    }

    @Override
    public String toString() {
        return "Usuario:\n  Nombre: " + this.getNombre() + "\n  Identificacion: " + this.getIdentificacion() + "\n  Tipo: " + this.getTipo();
    }

}