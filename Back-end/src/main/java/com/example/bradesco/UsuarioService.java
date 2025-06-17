package com.example.bradesco;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;


    public Usuario createUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);

    }

    public List<Usuario> getAllUsuarios(){
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> getUsuarioById(long id){
        return usuarioRepository.findById(id);
    }
    public Optional<Usuario> getUsuarioByEmail(String email){
        return usuarioRepository.findByEmail(email);
    }


    public void deleteUsuario(Long id){
        usuarioRepository.deleteById(id);

    }
}
