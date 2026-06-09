package br.com.sentinela.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "ocorrencia")
@Getter
@Setter
@NoArgsConstructor
public class Ocorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "tipo é obrigatório")
    private String tipo;

    @NotBlank(message = "nivelRisco é obrigatório")
    private String nivelRisco;

    private String descricao;

    @NotNull(message = "latitude é obrigatória")
    private Double latitude;

    @NotNull(message = "longitude é obrigatória")
    private Double longitude;

    private String bairro;

    @NotBlank(message = "cidade é obrigatória")
    private String cidade;

    private String status = "ativa";

    private LocalDateTime registradaEm = LocalDateTime.now();

    private LocalDateTime encerradaEm;
}
