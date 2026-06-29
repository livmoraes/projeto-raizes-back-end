package br.com.raizes.raizes_nordeste.controller;

import br.com.raizes.raizes_nordeste.model.Unidade;
import br.com.raizes.raizes_nordeste.service.UnidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/unidades") public class UnidadeController {
    @Autowired private UnidadeService unidadeService;

    @PostMapping public Unidade salvar(@RequestBody Unidade unidade){
        return unidadeService.salvar(unidade);
    }
    @GetMapping public List<Unidade>listar(){
        return unidadeService.listar();
    }
    @GetMapping("/{id}") public Unidade buscarPorId(@PathVariable Long id){
        return unidadeService.buscarPorId(id);
    }
    @DeleteMapping("/{id}") public void deletar(@PathVariable Long id){
        unidadeService.deletar(id);
    }

}
