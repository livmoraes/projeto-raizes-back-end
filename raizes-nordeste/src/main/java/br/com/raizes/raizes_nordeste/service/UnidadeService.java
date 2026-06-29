package br.com.raizes.raizes_nordeste.service;

import br.com.raizes.raizes_nordeste.model.Unidade;
import br.com.raizes.raizes_nordeste.repository.UnidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnidadeService {
    @Autowired private UnidadeRepository unidadeRepository;
    public Unidade salvar(Unidade unidade){
        return unidadeRepository.save(unidade);
    }
    public List<Unidade> listar(){
        return unidadeRepository.findAll();
    }
    public Unidade buscarPorId(Long id){
        return unidadeRepository.findById(id).orElse(null);
    }
    public void deletar(Long id){
        unidadeRepository.deleteById(id);
    }
}
