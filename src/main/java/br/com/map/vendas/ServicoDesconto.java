package br.com.map.vendas;

public class ServicoDesconto {

    public double aplicarDesconto(double total) {
        if (total > 500) {
            return total - (total * 0.1);
        }

        return total;
    }
}