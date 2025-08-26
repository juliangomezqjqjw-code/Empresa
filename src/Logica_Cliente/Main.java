/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica_Cliente;
import Logica_Negocio.Empleado;
import Logica_Negocio.Herramienta;
import java.util.Scanner;
/**
 *
 * @author anaco
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner Sc = new Scanner(System.in);        
// llamar a empleado
        String nombre;
        String apellido;
        String identificacion;
        
        // llamar a herramienta
        String id;
        String nombreH;
        
        // preguntamos 
        System.out.println("el nombre del empleado ");
        nombre =Sc.nextLine();
        System.out.println("el apellido del empleado  ");
        apellido = Sc.nextLine();
        System.out.println("la identificacion del empleado  ");
        identificacion = Sc.nextLine();
        Sc.nextLine();
        
        System.out.println("el id es: ");
        id = Sc.nextLine();
        System.out.println("el nombre de la herramienta :");
        nombreH = Sc.nextLine();
        
        // objeto de empleado y herramienta
        Herramienta objherramienta = new Herramienta(id, nombreH);
        Empleado objempleado = new Empleado(nombre, apellido, identificacion, objherramienta);
        
        // mostrar por pantalla 
        System.out.println("el nombre del empleado es :"+objempleado.getNombre());
        System.out.println("el apellido del empleado es:"+objempleado.getApellido());
        System.out.println("la identificacion del empleado es "+objempleado.getIdentificacion());
        System.out.println("el id de la herramienta es "+objempleado.getObjherramienta().getId());
        System.out.println("el nombre de la herramienta es "+objempleado.getObjherramienta().getNombreH());
        
        
        
        
        
    }
    
}
