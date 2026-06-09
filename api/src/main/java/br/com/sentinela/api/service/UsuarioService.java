package br.com.sentinela.api.service;

import br.com.sentinela.api.model.Usuario;
import br.com.sentinela.api.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Usuario cadastrar(Usuario novo) {
        if (novo.getSenha() == null || novo.getSenha().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "senha é obrigatória");
        }
        if (repository.existsByEmail(novo.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }
        novo.setId(null);
        // Prática de segurança: nunca guardamos a senha em texto puro — só o hash BCrypt.
        novo.setSenhaHash(encoder.encode(novo.getSenha()));
        novo.setSenha(null);
        return repository.save(novo);
    }

    public Usuario autenticar(String email, String senha) {
        Usuario usuario = repository.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas"));
        if (!encoder.matches(senha, usuario.getSenhaHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas");
        }
        return usuario;
    }

    // Usado pelo seeder para criar usuários já com hash.
    public Usuario salvarComHash(String nome, String email, String senha, String perfil) {
        Usuario u = new Usuario();
        u.setNome(nome);
        u.setEmail(email);
        u.setPerfil(perfil);
        u.setSenhaHash(encoder.encode(senha));
        return repository.save(u);
    }
}
