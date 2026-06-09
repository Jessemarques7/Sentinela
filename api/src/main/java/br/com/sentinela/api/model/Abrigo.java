package br.com.sentinela.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "abrigo")
@Getter
@Setter
@NoArgsConstructor
public class Abrigo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "nome é obrigatório")
    private String nome;

    @NotBlank(message = "endereco é obrigatório")
    private String endereco;

    private String bairro;

    @NotBlank(message = "cidade é obrigatória")
    private String cidade;

    private Double latitude;

    private Double longitude;

    @NotNull(message = "capacidadeMax é obrigatória")
    @Min(value = 1, message = "capacidadeMax deve ser maior que zero")
    private Integer capacidadeMax;

    @Min(value = 0, message = "ocupacaoAtual não pode ser negativa")
    private Integer ocupacaoAtual = 0;

    private String status = "aberto";

    private Long fkOcorrencia;

    private LocalDateTime abertoEm = LocalDateTime.now();
}
