package br.com.raizes.raizes_nordeste.service;

import br.com.raizes.raizes_nordeste.model.Produto;
import br.com.raizes.raizes_nordeste.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service public class ProdutoService {

    @Autowired private ProdutoRepository produtoRepository;

    public Produto salvar(Produto produto){
        return produtoRepository.save(produto);
    }
    public List<Produto> listar(){
        return produtoRepository.findAll();
    }
    public Produto buscarPorId(Long id){
        return produtoRepository.findById(id).orElse(null);
    }
    public void deletar(Long id){
        produtoRepository.deleteById(id);
    }
}
