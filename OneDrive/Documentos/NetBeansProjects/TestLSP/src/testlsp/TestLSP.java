/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testlsp;

/**
 *
 * @author VLADIMIR
 */
public class TestLSP {
    public static void main(String[] args) {
        //// Polimorfismo: tratamos a los objetos como Animal (la clase base)
        Animal a1= new Dog();
        Animal a2= new Cat();
        
        a1.makeSound();
        a2.makeSound();
    }
    
}

//Cuando usamos Animal a1 = new Dog(); o Animal a2 = new Cat();, 
//ambas sustituyen a la clase base sin romper el programa.
//Eso es aplicar correctamente LSP.