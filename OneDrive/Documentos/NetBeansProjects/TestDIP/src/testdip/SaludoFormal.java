/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testdip;

/**
 *
 * @author VLADIMIR
 */
class SaludoFormal implements SaludoService{// Implementación concreta: Saludo formal
    @Override
    public void saludar(String nombre) {
       System.out.println("Buenos dias " + nombre + ".");
    }   
}
