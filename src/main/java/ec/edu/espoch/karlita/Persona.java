/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.karlita;

/**
 *
 * @author HP
 */
public class Persona {
    
    public String Nombre;
    public String Apellido;
    public int edad;

    public Persona(String Nombre, String Apellido, int edad) {
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.edad = edad;
    }
    
   public void Mostrar(){
       System.out.println("dame tu nombre:"+Nombre);
       System.out.println("dame tu apellido:"+Apellido);
       System.out.println("edad:"+edad);
   }
   
}
