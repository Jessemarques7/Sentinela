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
class OcorrenciaControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    @Order(1)
    void listarRetornaListaComTresItensSeeded() throws Exception {
        mvc.perform(get("/api/ocorrencias"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(3))
            .andExpect(jsonPath("$[0].tipo").value("enchente"))
            .andExpect(jsonPath("$[1].tipo").value("incendio"))
            .andExpect(jsonPath("$[2].tipo").value("tempestade"));
    }

    @Test
    @Order(2)
    void buscarPorIdRetornaOcorrenciaCorreta() throws Exception {
        mvc.perform(get("/api/ocorrencias/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.tipo").value("enchente"))
            .andExpect(jsonPath("$.nivelRisco").value("critico"))
            .andExpect(jsonPath("$.cidade").value("São Paulo"))
            .andExpect(jsonPath("$.status").value("ativa"));
    }

    @Test
    @Order(3)
    void buscarPorIdInexistenteRetorna404() throws Exception {
        mvc.perform(get("/api/ocorrencias/999"))
            .andExpect(status().isNotFound());
    }

    @Test
    @Order(4)
    void criarOcorrenciaValidaRetorna201() throws Exception {
        String json = """
            {
              "tipo": "deslizamento",
              "nivelRisco": "critico",
              "descricao": "Encosta instabilizada após fortes chuvas",
              "latitude": -23.6000,
              "longitude": -46.7000,
              "bairro": "Jaraguá",
              "cidade": "São Paulo"
            }
            """;
        mvc.perform(post("/api/ocorrencias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").isNotEmpty())
            .andExpect(jsonPath("$.tipo").value("deslizamento"))
            .andExpect(jsonPath("$.nivelRisco").value("critico"))
            .andExpect(jsonPath("$.status").value("ativa"));
    }

    @Test
    @Order(5)
    void criarOcorrenciaSemTipoRetorna400ComCampos() throws Exception {
        String json = """
            {
              "nivelRisco": "alto",
              "latitude": -23.5,
              "longitude": -46.6,
              "cidade": "São Paulo"
            }
            """;
        mvc.perform(post("/api/ocorrencias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.campos.tipo").value("tipo é obrigatório"));
    }

    @Test
    @Order(6)
    void criarOcorrenciaSemCamposObrigatoriosRetorna400() throws Exception {
        String json = """
            {
              "descricao": "Sem tipo, nivelRisco, lat, lon e cidade"
            }
            """;
        mvc.perform(post("/api/ocorrencias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos").isMap());
    }

    @Test
    @Order(7)
    void atualizarOcorrenciaExistenteRetorna200() throws Exception {
        String json = """
            {
              "tipo": "enchente",
              "nivelRisco": "alto",
              "descricao": "Nível controlado após intervenção",
              "latitude": -23.5932,
              "longitude": -46.5838,
              "bairro": "Ipiranga",
              "cidade": "São Paulo",
              "status": "monitoramento"
            }
            """;
        mvc.perform(put("/api/ocorrencias/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.nivelRisco").value("alto"))
            .andExpect(jsonPath("$.status").value("monitoramento"));
    }

    @Test
    @Order(8)
    void atualizarOcorrenciaInexistenteRetorna404() throws Exception {
        String json = """
            {
              "tipo": "enchente",
              "nivelRisco": "alto",
              "latitude": -23.5,
              "longitude": -46.6,
              "cidade": "São Paulo"
            }
            """;
        mvc.perform(put("/api/ocorrencias/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isNotFound());
    }

    @Test
    @Order(9)
    void removerOcorrenciaExistenteRetorna204() throws Exception {
        mvc.perform(delete("/api/ocorrencias/3"))
            .andExpect(status().isNoContent());
    }

    @Test
    @Order(10)
    void removerOcorrenciaInexistenteRetorna404() throws Exception {
        mvc.perform(delete("/api/ocorrencias/999"))
            .andExpect(status().isNotFound());
    }
}
