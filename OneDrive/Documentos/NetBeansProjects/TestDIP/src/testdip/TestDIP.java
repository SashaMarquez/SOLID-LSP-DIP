/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testdip;

/**
 *
 * @author VLADIMIR
 */
public class TestDIP {
    public static void main(String[] args) {
        Persona p1= new Persona(new SaludoFormal());
        p1.presentarse("Carlos"); 
        
        Persona p2= new Persona(new SaludoInformal());
        p2.presentarse("Lucia");
    }   
}
