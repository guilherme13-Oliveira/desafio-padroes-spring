package com.exemplo.desafiopadroesspring.service;

import com.exemplo.desafiopadroesspring.model.Pedido;
import com.exemplo.desafiopadroesspring.singleton.PedidoManager;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidoService {

    private PedidoManager manager = PedidoManager.getInstance();

    public void criarPedido(Pedido pedido) {
        manager.adicionarPedido(pedido);
    }

    public List<Pedido> listarPedidos() {
        return manager.getPedidos();
    }
}
