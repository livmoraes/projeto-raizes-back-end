package br.com.raizes.raizes_nordeste.controller;

import br.com.raizes.raizes_nordeste.model.Usuario;
import br.com.raizes.raizes_nordeste.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController @RequestMapping("/usuarios") public class UsuarioController {
    @Autowired private UsuarioService usuarioService;

    @GetMapping("/") public String inicio() {
        return "Projeto Raízes do Nordeste está funcionando!";
    }
    @PostMapping public Usuario cadastroUsuario(@RequestBody Usuario usuario){
        return usuarioService.salvarUsuario(usuario);
    }
    @GetMapping public List<Usuario> listaUsuarios(){
        return usuarioService.listarUsuarios();
    }
    @GetMapping("/{id}")public Usuario buscUsuario(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }
    @DeleteMapping("/{id}") public void deletarUsuario(@PathVariable Long id){
        usuarioService.deletarUsuario(id);
    }
    @PutMapping("/{id}") public Usuario atualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuario){
        return usuarioService.atualizarUsuario(id, usuario);
    }
}
