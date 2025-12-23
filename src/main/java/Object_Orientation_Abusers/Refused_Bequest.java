/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Object_Orientation_Abusers;

/**
 *
 * @author HP
 */
public class Refused_Bequest {
    public class Ave {
        public void volar() {
            System.out.println("El ave vuela");
        }
    }

    public class Pinguino extends Ave {
        @Override
        public void volar() {
            throw new UnsupportedOperationException("Los pingüinos no vuelan");
        }
    }

}
