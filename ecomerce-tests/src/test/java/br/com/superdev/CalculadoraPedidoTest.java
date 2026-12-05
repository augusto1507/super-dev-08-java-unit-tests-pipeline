package br.com.superdev;

import org.junit.jupiter.api.Test;

import  static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQuantidadeTres(){
        CalculadoraPedido calculadora = new CalculadoraPedido();

        double subtotal = calculadora.calcularSubtotal(10.00,3);

        assertEquals(30.00,subtotal, 0.001);
    }

    @Test
    void deveCalcularSubtotalQuandoPrecoDezenoveENoventaEQuantidadeDois() {
        CalculadoraPedido calculadora = new CalculadoraPedido();

        double subtotal = calculadora.calcularSubtotal(19.90, 2);

        assertEquals(39.80, subtotal, 0.001);
    }

    @Test
    void deveCalcularSubtotalQuandoPrecoDozeECinquentaEQuantidadeTres() {
        CalculadoraPedido calculadora = new CalculadoraPedido();

        double subtotal = calculadora.calcularSubtotal(12.50, 3);

        assertEquals(37.50, subtotal, 0.001);
    }

    @Test
    void deveCalcularDescontoQuandoValorVinteQuatroEPercentualOnze(){
        CalculadoraPedido calculadora = new CalculadoraPedido();

        double subtotal = calculadora.calcularDesconto(24, 11);

        assertEquals(2.64, subtotal, 0.001);
    }

    @Test
    void deveCalcularDescontoQuandoValorDozeEPercentualCinquenta(){
        CalculadoraPedido calculadora = new CalculadoraPedido();

        double subtotal = calculadora.calcularDesconto(12, 50);

        assertEquals(6, subtotal, 0.001);
    }

    @Test
    void deveCalcularDescontoQuandoValorDezEPercentualDez(){
        CalculadoraPedido calculadora = new CalculadoraPedido();

        double subtotal = calculadora.calcularDesconto(10, 10);

        assertEquals(1, subtotal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorDezQuantidadeTresEPercentualDez(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10, 3, 10);
        assertEquals(27, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorVinteCincoQuantidadeQuatroEPercentualVinteCinco(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(25, 4, 25);
        assertEquals(75, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorDozeCinquentaQuantidadeOitoEPercentualQuinze(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(12.50, 8, 15);
        assertEquals(85, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorDezQuantidadeNoveEPercentualDez(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10, 9, 10);
        assertEquals(81, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorDezQuantidadeDezEPercentualDez(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10, 10, 10);
        assertEquals(85, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorVinteQuantidadeCincoEPercentualCinquenta(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(20, 5, 50);
        assertEquals(50, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorVinteQuantidadeCincoEPercentualSessenta() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(20, 5, 60);
        assertEquals(50, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorTotalQuandoValorDezQuantidadeDezEPercentualQuarentaOito(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10, 10, 48);
        assertEquals(50, valorFinal, 0.001);
    }
}
