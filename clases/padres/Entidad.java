package clases.padres; 

public class Entidad {
   
    private String identificacion;
    private String nombre;

    public Entidad(String identificacion, String nombre){
        this.nombre = nombre;
        this.identificacion = identificacion;
    }

    public String getIdentificacion() {
        return this.identificacion; 
    }

    public String getNombre() {
        return this.nombre; 
    }

}