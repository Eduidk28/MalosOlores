/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bloaters;

/**
 *
 * @author HP
 */
public class Long_Method {
    public void procesarPedido() {
    System.out.println("Iniciando pedido");

    double total = 0;
    double precio1 = 10.5;
    double precio2 = 20.0;
    double precio3 = 5.75;

    total = precio1 + precio2 + precio3;

    double iva = total * 0.12;
    total = total + iva;

    System.out.println("Total sin IVA: " + (total - iva));
    System.out.println("IVA: " + iva);
    System.out.println("Total a pagar: " + total);

    System.out.println("Pedido procesado correctamente");
    }
}
