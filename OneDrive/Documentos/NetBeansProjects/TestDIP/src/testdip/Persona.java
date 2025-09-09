/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testdip;

/**
 *
 * @author VLADIMIR
 */
class Persona {// Clase de alto nivel que depende de la abstracción
    private SaludoService saludoService;

    public Persona(SaludoService saludoService) {
        this.saludoService = saludoService;
    }

    public void presentarse(String nombre) {
        saludoService.saludar(nombre);
    }
}