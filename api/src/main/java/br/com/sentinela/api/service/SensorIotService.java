package br.com.sentinela.api.service;

import br.com.sentinela.api.model.SensorIot;
import br.com.sentinela.api.repository.SensorIotRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SensorIotService {

    private final SensorIotRepository repository;

    public SensorIotService(SensorIotRepository repository) {
        this.repository = repository;
    }

    public List<SensorIot> listar() {
        return repository.findAll();
    }

    public SensorIot buscar(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sensor " + id + " não encontrado"));
    }

    public SensorIot criar(SensorIot novo) {
        novo.setId(null);
        return repository.save(novo);
    }

    public SensorIot atualizar(Long id, SensorIot dados) {
        SensorIot atual = buscar(id);
        atual.setTipo(dados.getTipo());
        atual.setDescricao(dados.getDescricao());
        atual.setLatitude(dados.getLatitude());
        atual.setLongitude(dados.getLongitude());
        atual.setBairro(dados.getBairro());
        atual.setAtivo(dados.getAtivo());
        atual.setUltimoValor(dados.getUltimoValor());
        atual.setUnidade(dados.getUnidade());
        atual.setLidoEm(dados.getLidoEm());
        atual.setFkOcorrencia(dados.getFkOcorrencia());
        return repository.save(atual);
    }

    // Atualiza apenas a leitura do sensor (usado pela simulação IoT).
    public SensorIot registrarLeitura(Long id, Double valor) {
        SensorIot sensor = buscar(id);
        sensor.setUltimoValor(valor);
        sensor.setLidoEm(LocalDateTime.now());
        return repository.save(sensor);
    }

    public void remover(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Sensor " + id + " não encontrado");
        }
        repository.deleteById(id);
    }
}
