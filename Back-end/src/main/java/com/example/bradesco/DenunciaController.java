package com.example.bradesco;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/denuncias")
public class DenunciaController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private DenunciaRepository denunciaRepo;

    @PostMapping("/{email}")
    public ResponseEntity<?> denunciarUsuario(
            @PathVariable String email,
            @RequestBody Denuncia denuncia) {

        Optional<Usuario> usuarioOpt = usuarioRepo.findByEmail(email);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuário não encontrado");
        }

        denuncia.setUsuario(usuarioOpt.get());
        denunciaRepo.save(denuncia);

        return ResponseEntity.ok("Denúncia registrada com sucesso.");
    }

    @GetMapping("/{email}")
    public ResponseEntity<?> listarDenuncias(@PathVariable String email) {
        Optional<Usuario> usuarioOpt = usuarioRepo.findByEmail(email);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuário não encontrado");
        }

        return ResponseEntity.ok(usuarioOpt.get().getDenuncias());
    }
}
