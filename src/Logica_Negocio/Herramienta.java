/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author anaco
 */
public class Herramienta {
    private String id;
    public String nombreH;

    public Herramienta() {
    }

    public Herramienta(String id, String nombreH) {
        this.id = id;
        this.nombreH= nombreH;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreH() {
        return nombreH;
    }

    public void setNombreH(String nombreH) {
        this.nombreH = nombreH;
    }
    
    
    
    
}
