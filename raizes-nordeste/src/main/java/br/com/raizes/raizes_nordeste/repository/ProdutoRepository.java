package br.com.raizes.raizes_nordeste.repository;

import br.com.raizes.raizes_nordeste.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
