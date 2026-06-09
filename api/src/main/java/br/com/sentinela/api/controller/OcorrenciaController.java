package br.com.sentinela.api.controller;

import br.com.sentinela.api.model.Ocorrencia;
import br.com.sentinela.api.service.OcorrenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ocorrencias")
@Tag(name = "Ocorrências", description = "Gestão de ocorrências de desastres")
public class OcorrenciaController {

    private final OcorrenciaService service;

    public OcorrenciaController(OcorrenciaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todas as ocorrências")
    public List<Ocorrencia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma ocorrência por ID")
    public Ocorrencia buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cria uma nova ocorrência")
    public Ocorrencia criar(@Valid @RequestBody Ocorrencia ocorrencia) {
        return service.criar(ocorrencia);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma ocorrência existente")
    public Ocorrencia atualizar(@PathVariable Long id, @Valid @RequestBody Ocorrencia ocorrencia) {
        return service.atualizar(id, ocorrencia);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove uma ocorrência")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
