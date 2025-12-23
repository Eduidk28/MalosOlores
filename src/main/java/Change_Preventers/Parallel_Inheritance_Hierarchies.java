/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Change_Preventers;

/**
 *
 * @author HP
 */
public class Parallel_Inheritance_Hierarchies {
    abstract class Forma {
        abstract void dibujar();
    }

    class Circulo extends Forma {
        public void dibujar() {
            System.out.println("Dibujando círculo");
        }
    }

    class Cuadrado extends Forma {
        public void dibujar() {
            System.out.println("Dibujando cuadrado");
        }
    }

    
    abstract class Color {
        abstract void aplicar();
    }

    class Rojo extends Color {
        public void aplicar() {
            System.out.println("Color rojo");
        }
    }

    class Azul extends Color {
        public void aplicar() {
            System.out.println("Color azul");
        }
    }

}
