package br.com.map.vendas;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServicoDescontoTest {

    @Test
    void deveAplicarDescontoQuandoTotalForMaiorQueQuinhentos() {
        ServicoDesconto servicoDesconto = new ServicoDesconto();

        double totalComDesconto = servicoDesconto.aplicarDesconto(1000);

        assertEquals(900, totalComDesconto);
    }

    @Test
    void naoDeveAplicarDescontoQuandoTotalForMenorOuIgualAQuinhentos() {
        ServicoDesconto servicoDesconto = new ServicoDesconto();

        double totalSemDesconto = servicoDesconto.aplicarDesconto(500);

        assertEquals(500, totalSemDesconto);
    }
}