package br.com.sentinela.api.config;

import br.com.sentinela.api.model.Abrigo;
import br.com.sentinela.api.model.Ocorrencia;
import br.com.sentinela.api.model.SensorIot;
import br.com.sentinela.api.repository.AbrigoRepository;
import br.com.sentinela.api.repository.OcorrenciaRepository;
import br.com.sentinela.api.repository.SensorIotRepository;
import br.com.sentinela.api.service.UsuarioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Popula o banco H2 com dados de exemplo na inicialização,
 * espelhando o seed do modelo relacional (sentinela_banco.sql).
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final OcorrenciaRepository ocorrenciaRepo;
    private final AbrigoRepository abrigoRepo;
    private final SensorIotRepository sensorRepo;
    private final UsuarioService usuarioService;

    public DataSeeder(OcorrenciaRepository ocorrenciaRepo,
                      AbrigoRepository abrigoRepo,
                      SensorIotRepository sensorRepo,
                      UsuarioService usuarioService) {
        this.ocorrenciaRepo = ocorrenciaRepo;
        this.abrigoRepo = abrigoRepo;
        this.sensorRepo = sensorRepo;
        this.usuarioService = usuarioService;
    }

    @Override
    public void run(String... args) {

        Ocorrencia o1 = novaOcorrencia("enchente", "critico",
            "Rio transbordou após 80mm de chuva em 2h", -23.5932, -46.5838, "Ipiranga");
        Ocorrencia o2 = novaOcorrencia("incendio", "critico",
            "Fumaça detectada em galpão industrial", -23.5475, -46.6361, "Mooca");
        novaOcorrencia("tempestade", "medio",
            "Ventos de 80km/h previstos para as 18h", -30.0346, -51.2177, "Centro");

        novoAbrigo("Ginásio Municipal Ipiranga", "Rua Bom Pastor, 822", "Ipiranga", 400, 340, o1.getId());
        novoAbrigo("EMEF Santos Dumont", "Av. Bresser, 1900", "Mooca", 250, 105, o2.getId());
        novoAbrigo("Centro Comunitário V. Prudente", "Rua Carneiro Leão, 55", "V. Prudente", 200, 196, o1.getId());

        novoSensor("nivel_agua", "Sensor no Rio Tamanduateí", -23.5932, -46.5838, "Ipiranga", 83.0, "%", o1.getId());
        novoSensor("fumaca", "Detector CO2 área industrial", -23.5475, -46.6361, "Mooca", 430.0, "ppm", o2.getId());
        novoSensor("precipitacao", "Pluviômetro zona sul", -23.6200, -46.6300, "Jabaquara", 62.5, "mm/h", null);

        // Usuário admin com senha já em hash BCrypt (mesmas credenciais do app mobile).
        usuarioService.salvarComHash("Admin Sentinela", "admin@sentinela.com", "sentinela123", "admin");
    }

    private Ocorrencia novaOcorrencia(String tipo, String nivel, String desc,
                                      double lat, double lon, String bairro) {
        Ocorrencia o = new Ocorrencia();
        o.setTipo(tipo);
        o.setNivelRisco(nivel);
        o.setDescricao(desc);
        o.setLatitude(lat);
        o.setLongitude(lon);
        o.setBairro(bairro);
        o.setCidade("São Paulo");
        o.setStatus("ativa");
        return ocorrenciaRepo.save(o);
    }

    private void novoAbrigo(String nome, String endereco, String bairro,
                            int capacidade, int ocupacao, Long fkOcorrencia) {
        Abrigo a = new Abrigo();
        a.setNome(nome);
        a.setEndereco(endereco);
        a.setBairro(bairro);
        a.setCidade("São Paulo");
        a.setCapacidadeMax(capacidade);
        a.setOcupacaoAtual(ocupacao);
        a.setStatus("aberto");
        a.setFkOcorrencia(fkOcorrencia);
        abrigoRepo.save(a);
    }

    private void novoSensor(String tipo, String desc, double lat, double lon,
                            String bairro, double valor, String unidade, Long fkOcorrencia) {
        SensorIot s = new SensorIot();
        s.setTipo(tipo);
        s.setDescricao(desc);
        s.setLatitude(lat);
        s.setLongitude(lon);
        s.setBairro(bairro);
        s.setUltimoValor(valor);
        s.setUnidade(unidade);
        s.setLidoEm(LocalDateTime.now());
        s.setFkOcorrencia(fkOcorrencia);
        sensorRepo.save(s);
    }
}
