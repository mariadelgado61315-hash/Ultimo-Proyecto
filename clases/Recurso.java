package clases;

import java.util.ArrayList;
import java.util.List;

import clases.padres.Entidad;

public class Recurso extends Entidad {

    private String tipo;

    public Recurso(String idetificacion, String nombre, String tipo){
        super(idetificacion, nombre);
        setTipo(tipo);
    }

    public void setTipo(String tipo) {
        //Los varlores permitidos son: Cancha, Sala, Laboratorio
        List<String> tiposPermitdos = new ArrayList<>();
        tiposPermitdos.add("Cancha");
        tiposPermitdos.add("Sala");
        tiposPermitdos.add("Laboratorio");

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
            System.out.println("Tipo invalido: Los varlores permitidos son: Cancha, Sala, Laboratorio");
        }
    }

    public String getTipo() {
        return this.tipo; 
    }

    @Override
    public String toString() {
        return "Recurso:\n  Nombre: " + this.getNombre() + "\n  Identificacion: " + this.getIdentificacion() + "\n  Tipo: " + this.getTipo();
    }

}