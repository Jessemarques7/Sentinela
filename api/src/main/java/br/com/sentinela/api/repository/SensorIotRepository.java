package br.com.sentinela.api.repository;

import br.com.sentinela.api.model.SensorIot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SensorIotRepository extends JpaRepository<SensorIot, Long> {

    List<SensorIot> findByTipo(String tipo);
}
