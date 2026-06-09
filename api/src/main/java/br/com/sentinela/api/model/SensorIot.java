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
@Table(name = "sensor_iot")
@Getter
@Setter
@NoArgsConstructor
public class SensorIot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "tipo é obrigatório")
    private String tipo;

    private String descricao;

    @NotNull(message = "latitude é obrigatória")
    private Double latitude;

    @NotNull(message = "longitude é obrigatória")
    private Double longitude;

    private String bairro;

    private Boolean ativo = true;

    private Double ultimoValor;

    private String unidade;

    private LocalDateTime lidoEm;

    private Long fkOcorrencia;

    private LocalDateTime instaladoEm = LocalDateTime.now();
}
