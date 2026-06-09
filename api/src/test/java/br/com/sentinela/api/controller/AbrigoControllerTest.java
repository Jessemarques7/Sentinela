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
class AbrigoControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    @Order(1)
    void listarRetornaTresAbrigosSeeded() throws Exception {
        mvc.perform(get("/api/abrigos"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(3))
            .andExpect(jsonPath("$[0].nome").value("Ginásio Municipal Ipiranga"))
            .andExpect(jsonPath("$[1].nome").value("EMEF Santos Dumont"))
            .andExpect(jsonPath("$[2].nome").value("Centro Comunitário V. Prudente"));
    }

    @Test
    @Order(2)
    void buscarPorIdRetornaAbrigoCorreto() throws Exception {
        mvc.perform(get("/api/abrigos/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.nome").value("Ginásio Municipal Ipiranga"))
            .andExpect(jsonPath("$.cidade").value("São Paulo"))
            .andExpect(jsonPath("$.capacidadeMax").value(400))
            .andExpect(jsonPath("$.ocupacaoAtual").value(340))
            .andExpect(jsonPath("$.status").value("aberto"));
    }

    @Test
    @Order(3)
    void buscarPorIdInexistenteRetorna404() throws Exception {
        mvc.perform(get("/api/abrigos/999"))
            .andExpect(status().isNotFound());
    }

    @Test
    @Order(4)
    void criarAbrigoValidoRetorna201() throws Exception {
        String json = """
            {
              "nome": "Escola Estadual Prof. Zuza",
              "endereco": "Av. Paulista, 1000",
              "bairro": "Bela Vista",
              "cidade": "São Paulo",
              "latitude": -23.5613,
              "longitude": -46.6560,
              "capacidadeMax": 300
            }
            """;
        mvc.perform(post("/api/abrigos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").isNotEmpty())
            .andExpect(jsonPath("$.nome").value("Escola Estadual Prof. Zuza"))
            .andExpect(jsonPath("$.capacidadeMax").value(300))
            .andExpect(jsonPath("$.ocupacaoAtual").value(0))
            .andExpect(jsonPath("$.status").value("aberto"));
    }

    @Test
    @Order(5)
    void criarAbrigoSemNomeRetorna400() throws Exception {
        String json = """
            {
              "endereco": "Rua Sem Nome, 1",
              "cidade": "São Paulo",
              "capacidadeMax": 100
            }
            """;
        mvc.perform(post("/api/abrigos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.nome").value("nome é obrigatório"));
    }

    @Test
    @Order(6)
    void criarAbrigoCapacidadeZeroRetorna400() throws Exception {
        String json = """
            {
              "nome": "Abrigo Inválido",
              "endereco": "Rua X, 1",
              "cidade": "São Paulo",
              "capacidadeMax": 0
            }
            """;
        mvc.perform(post("/api/abrigos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.capacidadeMax").exists());
    }

    @Test
    @Order(7)
    void atualizarAbrigoExistenteRetorna200() throws Exception {
        String json = """
            {
              "nome": "Ginásio Municipal Ipiranga",
              "endereco": "Rua Bom Pastor, 822",
              "bairro": "Ipiranga",
              "cidade": "São Paulo",
              "capacidadeMax": 400,
              "ocupacaoAtual": 380,
              "status": "lotado"
            }
            """;
        mvc.perform(put("/api/abrigos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.ocupacaoAtual").value(380))
            .andExpect(jsonPath("$.status").value("lotado"));
    }

    @Test
    @Order(8)
    void atualizarAbrigoInexistenteRetorna404() throws Exception {
        String json = """
            {
              "nome": "Abrigo X",
              "endereco": "Rua X, 1",
              "cidade": "São Paulo",
              "capacidadeMax": 100
            }
            """;
        mvc.perform(put("/api/abrigos/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isNotFound());
    }

    @Test
    @Order(9)
    void removerAbrigoExistenteRetorna204() throws Exception {
        mvc.perform(delete("/api/abrigos/3"))
            .andExpect(status().isNoContent());
    }

    @Test
    @Order(10)
    void removerAbrigoInexistenteRetorna404() throws Exception {
        mvc.perform(delete("/api/abrigos/999"))
            .andExpect(status().isNotFound());
    }
}
