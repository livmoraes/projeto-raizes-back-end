package br.com.raizes.raizes_nordeste.controller;

import br.com.raizes.raizes_nordeste.model.Produto;
import br.com.raizes.raizes_nordeste.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/produtos") public class ProdutoController {
    @Autowired private ProdutoService produtoService;

    @PostMapping public Produto salvar(@RequestBody Produto produto){
        return produtoService.salvar(produto);
    }
    @GetMapping public List<Produto> listar(){
        return produtoService.listar();
    }
    @GetMapping("/{id}") public Produto buscarPorId(@PathVariable Long id){
        return produtoService.buscarPorId(id);
    }
    @DeleteMapping("/{id}") public void deletar(@PathVariable Long id){
        produtoService.deletar(id);
    }

}
