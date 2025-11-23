package com.tp8.ecommerce;

public class PayPal implements Pago {

    /**
     *
     * @param monto
     */
    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con PayPal por $" + monto);
    }
}
