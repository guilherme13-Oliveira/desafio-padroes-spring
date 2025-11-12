package com.exemplo.desafiopadroesspring.controller;

import com.exemplo.desafiopadroesspring.model.Pedido;
import com.exemplo.desafiopadroesspring.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService service;

    @PostMapping
    public String criarPedido(@RequestBody Pedido pedido) {
        service.criarPedido(pedido);
        return "Pedido criado com sucesso!";
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return service.listarPedidos();
    }
}