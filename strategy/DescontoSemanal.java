package com.exemplo.desafiopadroesspring.strategy;

import com.exemplo.desafiopadroesspring.model.Pedido;

public class DescontoSemanal implements DescontoStrategy {
    @Override
    public double aplicarDesconto(Pedido pedido) {
        return pedido.getDoces().size() * 0.1; // exemplo simples
    }
}