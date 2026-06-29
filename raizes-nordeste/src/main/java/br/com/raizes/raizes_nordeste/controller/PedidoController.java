package br.com.raizes.raizes_nordeste.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.com.raizes.raizes_nordeste.enums.CanalPedido;
import br.com.raizes.raizes_nordeste.model.Pedido;
import br.com.raizes.raizes_nordeste.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public List<Pedido> listarTodos(
            @RequestParam(required = false) CanalPedido canalPedido) {

        if (canalPedido != null) {
            return pedidoService.listarPorCanal(canalPedido);
        }

        return pedidoService.listarTodos();
    }

    @PostMapping
    public Pedido criarPedido(@RequestBody @jakarta.validation.Valid Pedido pedido) {
        return pedidoService.criarPedido(pedido); 
    }

    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        return pedidoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @RequestBody Pedido pedido) {
        return pedidoService.atualizar(id, pedido);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        pedidoService.deletar(id);
    }

    @PutMapping("/{id}/pagar")
    public Pedido pagar(@PathVariable Long id) {
        return pedidoService.pagarPedido(id);
    }
}