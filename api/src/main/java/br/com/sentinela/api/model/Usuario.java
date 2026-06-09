package br.com.sentinela.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "nome é obrigatório")
    private String nome;

    @NotBlank(message = "email é obrigatório")
    @Email(message = "email inválido")
    @Column(unique = true)
    private String email;

    // Recebe a senha em texto no cadastro/login, mas nunca é serializada de volta na resposta.
    // Não é persistida (transient) nem validada em tempo de persistência — a obrigatoriedade
    // é checada na camada de service, no cadastro.
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private transient String senha;

    // Hash BCrypt persistido (nunca exposto no JSON de resposta).
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String senhaHash;

    private String perfil = "operador";

    private Boolean ativo = true;

    private LocalDateTime criadoEm = LocalDateTime.now();
}
