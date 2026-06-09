package br.com.sentinela.api.service;

import br.com.sentinela.api.model.Abrigo;
import br.com.sentinela.api.repository.AbrigoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AbrigoService {

    private final AbrigoRepository repository;

    public AbrigoService(AbrigoRepository repository) {
        this.repository = repository;
    }

    public List<Abrigo> listar() {
        return repository.findAll();
    }

    public Abrigo buscar(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Abrigo " + id + " não encontrado"));
    }

    public Abrigo criar(Abrigo novo) {
        novo.setId(null);
        validarOcupacao(novo);
        return repository.save(novo);
    }

    public Abrigo atualizar(Long id, Abrigo dados) {
        Abrigo atual = buscar(id);
        atual.setNome(dados.getNome());
        atual.setEndereco(dados.getEndereco());
        atual.setBairro(dados.getBairro());
        atual.setCidade(dados.getCidade());
        atual.setLatitude(dados.getLatitude());
        atual.setLongitude(dados.getLongitude());
        atual.setCapacidadeMax(dados.getCapacidadeMax());
        atual.setOcupacaoAtual(dados.getOcupacaoAtual());
        atual.setStatus(dados.getStatus());
        atual.setFkOcorrencia(dados.getFkOcorrencia());
        validarOcupacao(atual);
        return repository.save(atual);
    }

    public void remover(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Abrigo " + id + " não encontrado");
        }
        repository.deleteById(id);
    }

    // Regra de negócio: ocupação não pode exceder a capacidade (espelha o CHECK do banco).
    private void validarOcupacao(Abrigo abrigo) {
        if (abrigo.getOcupacaoAtual() != null
            && abrigo.getCapacidadeMax() != null
            && abrigo.getOcupacaoAtual() > abrigo.getCapacidadeMax()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "ocupacaoAtual não pode ser maior que capacidadeMax");
        }
    }
}
