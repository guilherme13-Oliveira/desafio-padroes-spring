package com.exemplo.desafiopadroesspring.factory;

import com.exemplo.desafiopadroesspring.model.Doce;

public class DoceFactory {
    public static Doce criarDoce(String tipo) {
        switch (tipo.toLowerCase()) {
            case "chocolate":
                return new Doce("Chocolate", 2.0);
            case "bala":
                return new Doce("Bala", 0.5);
            case "pirulito":
                return new Doce("Pirulito", 1.0);
            default:
                return new Doce("Doce Genérico", 1.0);
        }
    }
}