package com.tp8.main;

import com.tp8.ecommerce.*;

public class MainEcommerce {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Camila");

        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Mouse", 5000));
        pedido.agregarProducto(new Producto("Teclado", 8000));

        double total = pedido.calcularTotal();

        System.out.println("Total del pedido: $" + total);

        // Pago con tarjeta con descuento
        TarjetaCredito tc = new TarjetaCredito();
        double totalConDescuento = tc.aplicarDescuento(total);
        tc.procesarPago(totalConDescuento);

        // Notificar cambio de estado
        pedido.cambiarEstado("ENVIADO");
    }
}
