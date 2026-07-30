package com.barbara.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbara.clinica.model.Usuario;
import com.barbara.clinica.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
    }

    public Usuario cadastrar(Usuario usuario) {

        if (usuario.getEmail().isBlank()) {
            throw new RuntimeException("Email obrigatório.");
        }

        if (usuario.getSenha().isBlank()) {
            throw new RuntimeException("Senha obrigatória.");
        }

        return usuarioRepository.save(usuario);
    }

    public Usuario atualizar(Long id, Usuario novoUsuario) {

        Usuario usuario = buscarPorId(id);

        usuario.setNome(novoUsuario.getNome());
        usuario.setEmail(novoUsuario.getEmail());
        usuario.setSenha(novoUsuario.getSenha());
        usuario.setTipo(novoUsuario.getTipo());

        return usuarioRepository.save(usuario);
    }

    public void excluir(Long id) {

        Usuario usuario = buscarPorId(id);

        usuarioRepository.delete(usuario);
    }

}