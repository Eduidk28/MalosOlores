/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Change_Preventers;

/**
 *
 * @author HP
 */
public class Shotgun_Surgery {
    public class Cliente {
        public String getNombre() {
            return "Juan";
        }
    }

    public class Factura {
        public void imprimir() {
            Cliente c = new Cliente();
            System.out.println(c.getNombre());
        }
    }

    public class Envio {
        public void procesar() {
            Cliente c = new Cliente();
            System.out.println(c.getNombre());
        }
    }

}
