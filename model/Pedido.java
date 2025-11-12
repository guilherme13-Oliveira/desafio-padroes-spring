package com.exemplo.desafiopadroesspring.model;

import java.util.List;

public class Pedido {
    private List<Doce> doces;

    public Pedido(List<Doce> doces) {
        this.doces = doces;
    }

    public List<Doce> getDoces() {
        return doces;
    }
}
