package br.com.raizes.raizes_nordeste.service;

import br.com.raizes.raizes_nordeste.model.Usuario;
import br.com.raizes.raizes_nordeste.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service public class UsuarioService {
    @Autowired private UsuarioRepository usuarioRepository;

    public Usuario salvarUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);
    }
    public List<Usuario> listarUsuarios(){
        return usuarioRepository.findAll();
    }
    public Usuario buscarPorId(Long id){
        return usuarioRepository.findById(id).orElse(null);
    }
    public void deletarUsuario(Long id){
        usuarioRepository.deleteById(id);
    }
    public Usuario atualizarUsuario(Long id, Usuario usuarioAtualizado){
        usuarioAtualizado.setId(id);
        return usuarioRepository.save(usuarioAtualizado);
    }
}
