package br.com.sentinela.api.service;

import br.com.sentinela.api.model.Ocorrencia;
import br.com.sentinela.api.repository.OcorrenciaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OcorrenciaService {

    private final OcorrenciaRepository repository;

    public OcorrenciaService(OcorrenciaRepository repository) {
        this.repository = repository;
    }

    public List<Ocorrencia> listar() {
        return repository.findAll();
    }

    public Ocorrencia buscar(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ocorrência " + id + " não encontrada"));
    }

    public Ocorrencia criar(Ocorrencia nova) {
        nova.setId(null);
        return repository.save(nova);
    }

    public Ocorrencia atualizar(Long id, Ocorrencia dados) {
        Ocorrencia atual = buscar(id);
        atual.setTipo(dados.getTipo());
        atual.setNivelRisco(dados.getNivelRisco());
        atual.setDescricao(dados.getDescricao());
        atual.setLatitude(dados.getLatitude());
        atual.setLongitude(dados.getLongitude());
        atual.setBairro(dados.getBairro());
        atual.setCidade(dados.getCidade());
        atual.setStatus(dados.getStatus());
        atual.setEncerradaEm(dados.getEncerradaEm());
        return repository.save(atual);
    }

    public void remover(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ocorrência " + id + " não encontrada");
        }
        repository.deleteById(id);
    }
}
