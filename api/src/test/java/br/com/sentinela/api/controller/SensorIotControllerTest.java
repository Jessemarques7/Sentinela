package br.com.sentinela.api.controller;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SensorIotControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    @Order(1)
    void listarRetornaTresSensoresSeeded() throws Exception {
        mvc.perform(get("/api/sensores"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(3))
            .andExpect(jsonPath("$[0].tipo").value("nivel_agua"))
            .andExpect(jsonPath("$[1].tipo").value("fumaca"))
            .andExpect(jsonPath("$[2].tipo").value("precipitacao"));
    }

    @Test
    @Order(2)
    void buscarPorIdRetornaSensorCorreto() throws Exception {
        mvc.perform(get("/api/sensores/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.tipo").value("nivel_agua"))
            .andExpect(jsonPath("$.ultimoValor").value(83.0))
            .andExpect(jsonPath("$.unidade").value("%"))
            .andExpect(jsonPath("$.ativo").value(true));
    }

    @Test
    @Order(3)
    void buscarPorIdInexistenteRetorna404() throws Exception {
        mvc.perform(get("/api/sensores/999"))
            .andExpect(status().isNotFound());
    }

    @Test
    @Order(4)
    void criarSensorValidoRetorna201() throws Exception {
        String json = """
            {
              "tipo": "temperatura",
              "descricao": "Sensor térmico área de risco",
              "latitude": -23.6500,
              "longitude": -46.7200,
              "bairro": "Santo André",
              "unidade": "°C"
            }
            """;
        mvc.perform(post("/api/sensores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").isNotEmpty())
            .andExpect(jsonPath("$.tipo").value("temperatura"))
            .andExpect(jsonPath("$.ativo").value(true));
    }

    @Test
    @Order(5)
    void criarSensorSemTipoRetorna400() throws Exception {
        String json = """
            {
              "descricao": "Sensor sem tipo",
              "latitude": -23.5,
              "longitude": -46.6
            }
            """;
        mvc.perform(post("/api/sensores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.tipo").value("tipo é obrigatório"));
    }

    @Test
    @Order(6)
    void criarSensorSemCoordenadasRetorna400() throws Exception {
        String json = """
            {
              "tipo": "fumaca"
            }
            """;
        mvc.perform(post("/api/sensores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.latitude").exists())
            .andExpect(jsonPath("$.campos.longitude").exists());
    }

    @Test
    @Order(7)
    void atualizarSensorExistenteRetorna200() throws Exception {
        String json = """
            {
              "tipo": "nivel_agua",
              "descricao": "Sensor no Rio Tamanduateí - atualizado",
              "latitude": -23.5932,
              "longitude": -46.5838,
              "bairro": "Ipiranga",
              "unidade": "%",
              "ativo": true
            }
            """;
        mvc.perform(put("/api/sensores/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.descricao").value("Sensor no Rio Tamanduateí - atualizado"));
    }

    @Test
    @Order(8)
    void atualizarSensorInexistenteRetorna404() throws Exception {
        String json = """
            {
              "tipo": "fumaca",
              "latitude": -23.5,
              "longitude": -46.6
            }
            """;
        mvc.perform(put("/api/sensores/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isNotFound());
    }

    @Test
    @Order(9)
    void registrarLeituraAtualizaUltimoValor() throws Exception {
        mvc.perform(patch("/api/sensores/1/leitura")
                .param("valor", "95.5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.ultimoValor").value(95.5))
            .andExpect(jsonPath("$.lidoEm").isNotEmpty());
    }

    @Test
    @Order(10)
    void registrarLeituraSensorInexistenteRetorna404() throws Exception {
        mvc.perform(patch("/api/sensores/999/leitura")
                .param("valor", "50.0"))
            .andExpect(status().isNotFound());
    }

    @Test
    @Order(11)
    void removerSensorExistenteRetorna204() throws Exception {
        mvc.perform(delete("/api/sensores/3"))
            .andExpect(status().isNoContent());
    }

    @Test
    @Order(12)
    void removerSensorInexistenteRetorna404() throws Exception {
        mvc.perform(delete("/api/sensores/999"))
            .andExpect(status().isNotFound());
    }
}
