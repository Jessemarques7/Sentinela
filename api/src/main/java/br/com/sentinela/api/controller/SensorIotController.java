package br.com.sentinela.api.controller;

import br.com.sentinela.api.model.SensorIot;
import br.com.sentinela.api.service.SensorIotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sensores")
@Tag(name = "Sensores IoT", description = "Sensores de monitoramento (nível de água, fumaça, etc.)")
public class SensorIotController {

    private final SensorIotService service;

    public SensorIotController(SensorIotService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todos os sensores")
    public List<SensorIot> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um sensor por ID")
    public SensorIot buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra um novo sensor")
    public SensorIot criar(@Valid @RequestBody SensorIot sensor) {
        return service.criar(sensor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um sensor existente")
    public SensorIot atualizar(@PathVariable Long id, @Valid @RequestBody SensorIot sensor) {
        return service.atualizar(id, sensor);
    }

    @PatchMapping("/{id}/leitura")
    @Operation(summary = "Registra uma nova leitura do sensor (usado pela simulação IoT)")
    public SensorIot registrarLeitura(@PathVariable Long id, @RequestParam Double valor) {
        return service.registrarLeitura(id, valor);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove um sensor")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
