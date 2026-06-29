package br.com.raizes.raizes_nordeste.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.raizes.raizes_nordeste.enums.CanalPedido;
import br.com.raizes.raizes_nordeste.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido>findByCanalPedido(CanalPedido canalPedido);
}
