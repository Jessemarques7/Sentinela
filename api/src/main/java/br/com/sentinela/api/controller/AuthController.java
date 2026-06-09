package br.com.sentinela.api.controller;

import br.com.sentinela.api.dto.LoginRequest;
import br.com.sentinela.api.model.Usuario;
import br.com.sentinela.api.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticação", description = "Login com verificação de senha por hash BCrypt")
public class AuthController {

    private final UsuarioService service;

    public AuthController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/login")
    @Operation(summary = "Autentica um usuário (e-mail + senha)")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest request) {
        Usuario usuario = service.autenticar(request.email(), request.senha());
        return Map.of(
            "mensagem", "Login efetuado com sucesso",
            "id", usuario.getId(),
            "nome", usuario.getNome(),
            "email", usuario.getEmail(),
            "perfil", usuario.getPerfil()
        );
    }
}
