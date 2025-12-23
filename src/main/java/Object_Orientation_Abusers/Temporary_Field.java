/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Object_Orientation_Abusers;

/**
 *
 * @author HP
 */
public class Temporary_Field {
    public class Reporte {
        private double total;
        private double descuento;

        public void generarReporte(boolean aplicarDescuento) {
            if (aplicarDescuento) {
                descuento = total * 0.1;
                total = total - descuento;
            }
            System.out.println("Total: " + total);
        }
    }

}
