package br.com.raizes.raizes_nordeste.model;

import br.com.raizes.raizes_nordeste.enums.CanalPedido;
import br.com.raizes.raizes_nordeste.enums.StatusPedido;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity 
@Table(name = "pedidos") 
public class Pedido{

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "valorTotal é obrigatório")
    @Positive(message = "valorTotal deve ser maior que zero")
    private Double valorTotal;

    @Enumerated(EnumType.STRING)
    private StatusPedido statusPedido;

    @NotNull(message = "canalPedido é obrigatório")
    @Enumerated(EnumType.STRING)
    private CanalPedido canalPedido;

    
    public Pedido() {
    }
    public Long getId(){
        return id;
    }
    public Double getValorTotal(){
        return valorTotal;
    }
    public void setValorTotal(Double valorTotal){
        this.valorTotal = valorTotal;
    }
    public StatusPedido getStatusPedido(){
        return statusPedido;
    }
    public void setStatusPedido(StatusPedido statusPedido){
        this.statusPedido = statusPedido;
    }
    public CanalPedido getCanalPedido(){
        return canalPedido;
    }
    public void setCanalPedido(CanalPedido canalPedido){
        this.canalPedido = canalPedido;
    }
}

