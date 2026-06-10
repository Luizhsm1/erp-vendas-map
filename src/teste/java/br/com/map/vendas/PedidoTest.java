package br.com.map.vendas;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoTest {

    @Test
    void deveCalcularTotalDoPedido() {
        Cliente cliente = new Cliente("Luiz");

        Produto notebook = new Produto("Notebook", 3000);
        Produto mouse = new Produto("Mouse", 100);

        Pedido pedido = new Pedido(
                cliente,
                List.of(
                        new ItemPedido(notebook, 1),
                        new ItemPedido(mouse, 2)
                )
        );

        double total = pedido.calcularTotal();

        assertEquals(3200, total);
    }
}