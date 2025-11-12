package com.exemplo.desafiopadroesspring.strategy;

import com.exemplo.desafiopadroesspring.model.Pedido;

public interface DescontoStrategy {
    double aplicarDesconto(Pedido pedido);
}