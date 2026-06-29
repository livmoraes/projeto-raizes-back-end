package br.com.raizes.raizes_nordeste.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.raizes.raizes_nordeste.enums.CanalPedido;
import br.com.raizes.raizes_nordeste.enums.StatusPedido;
import br.com.raizes.raizes_nordeste.model.Pedido;
import br.com.raizes.raizes_nordeste.repository.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public List<Pedido> listarPorCanal(CanalPedido canalPedido) {
        return pedidoRepository.findByCanalPedido(canalPedido);
    }

    public Pedido criarPedido(Pedido pedido) {

        if (pedido.getCanalPedido() == null) {
            throw new RuntimeException("canalPedido é obrigatório");
        }

        pedido.setStatusPedido(StatusPedido.AGUARDANDO_PAGAMENTO);

        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    public void deletar(Long id) {
        pedidoRepository.deleteById(id);
    }

    public Pedido atualizar(Long id, Pedido pedidoAtualizado) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedido.setValorTotal(pedidoAtualizado.getValorTotal());

        if (pedidoAtualizado.getStatusPedido() != null) {
            pedido.setStatusPedido(pedidoAtualizado.getStatusPedido());
        }

        if (pedidoAtualizado.getCanalPedido() != null) {
            pedido.setCanalPedido(pedidoAtualizado.getCanalPedido());
        }

        return pedidoRepository.save(pedido);
    }

    public Pedido pagarPedido(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        if (pedido.getStatusPedido() != StatusPedido.AGUARDANDO_PAGAMENTO) {
            throw new RuntimeException("Pedido não está aguardando pagamento");
        }

        if (Math.random() < 0.3){
            throw new RuntimeException("Pagamento recusado");
        }

        pedido.setStatusPedido(StatusPedido.PAGO);

        return pedidoRepository.save(pedido);
    }
}