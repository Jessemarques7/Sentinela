package br.com.sentinela.api.controller;

import br.com.sentinela.api.model.Abrigo;
import br.com.sentinela.api.service.AbrigoService;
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
@RequestMapping("/api/abrigos")
@Tag(name = "Abrigos", description = "Gestão de abrigos e ocupação")
public class AbrigoController {

    private final AbrigoService service;

    public AbrigoController(AbrigoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todos os abrigos")
    public List<Abrigo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um abrigo por ID")
    public Abrigo buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cria um novo abrigo")
    public Abrigo criar(@Valid @RequestBody Abrigo abrigo) {
        return service.criar(abrigo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um abrigo existente")
    public Abrigo atualizar(@PathVariable Long id, @Valid @RequestBody Abrigo abrigo) {
        return service.atualizar(id, abrigo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove um abrigo")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
