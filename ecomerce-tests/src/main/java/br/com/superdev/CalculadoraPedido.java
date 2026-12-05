package br.com.superdev;

public class CalculadoraPedido {
    public double calcularSubtotal(double precoUnitario, int quantodade){
        double subtotal = precoUnitario * quantodade;
        return Math.round(subtotal * 100) / 100.0;
    }
}
