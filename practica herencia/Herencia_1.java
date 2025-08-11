/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_p2;

/**
 *
 * @author diani
 */
public class Herencia_1 {
    public static void main(String[]args){
        persona persona = new persona();
        persona.setNombre(" Sofía");
        persona.setCiudad(" Querétaro");
        persona.setFechaNacimiento(" 18/06/2010");
       
        persona.datos();
        
        
        Alumno alumno = new Alumno();
        alumno.setCarrera("Medicina");
        alumno.setEscuela("UNAM");
        alumno.setSalon("15A");
        
        alumno.escolar();
        
         
    }
}
    
    
            

