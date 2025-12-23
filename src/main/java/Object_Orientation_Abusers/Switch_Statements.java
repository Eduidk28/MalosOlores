/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Object_Orientation_Abusers;

/**
 *
 * @author HP
 */
public class Switch_Statements {
    public class Calculadora {
        public double calcular(String operacion, double a, double b) {
            return switch (operacion) {
                case "suma" -> a + b;
                case "resta" -> a - b;
                case "multiplicacion" -> a * b;
                case "division" -> a / b;
                default -> 0;
            };
        }
    }

}
