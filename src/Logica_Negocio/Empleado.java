/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author anaco
 */
public class Empleado {
    public String nombre;
    public String apellido;
    private String identificacion;
    Herramienta objherramienta;

    

    public Empleado() {
    }

    public Empleado(String nombre, String apellido, String identificacion, Herramienta objherramienta) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.identificacion = identificacion;
        this.objherramienta = objherramienta;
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

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }
    
    public Herramienta getObjherramienta() {
        return objherramienta;
    }

    public void setObjherramienta(Herramienta objherramienta) {
        this.objherramienta = objherramienta;
    }
    
    
    
    
}
