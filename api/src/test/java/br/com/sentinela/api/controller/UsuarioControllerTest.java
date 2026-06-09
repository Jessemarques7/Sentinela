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
class UsuarioControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    @Order(1)
    void listarRetornaUsuarioAdminSeeded() throws Exception {
        mvc.perform(get("/api/usuarios"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].nome").value("Admin Sentinela"))
            .andExpect(jsonPath("$[0].email").value("admin@sentinela.com"))
            .andExpect(jsonPath("$[0].perfil").value("admin"))
            .andExpect(jsonPath("$[0].ativo").value(true));
    }

    @Test
    @Order(2)
    void listarNaoExpoeHashDeSenha() throws Exception {
        mvc.perform(get("/api/usuarios"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].senha").doesNotExist())
            .andExpect(jsonPath("$[0].senhaHash").doesNotExist());
    }

    @Test
    @Order(3)
    void cadastrarUsuarioValidoRetorna201() throws Exception {
        String json = """
            {
              "nome": "Operador Silva",
              "email": "silva@sentinela.com",
              "senha": "operador123",
              "perfil": "operador"
            }
            """;
        mvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").isNotEmpty())
            .andExpect(jsonPath("$.nome").value("Operador Silva"))
            .andExpect(jsonPath("$.email").value("silva@sentinela.com"))
            .andExpect(jsonPath("$.perfil").value("operador"))
            .andExpect(jsonPath("$.ativo").value(true))
            .andExpect(jsonPath("$.senha").doesNotExist())
            .andExpect(jsonPath("$.senhaHash").doesNotExist());
    }

    @Test
    @Order(4)
    void cadastrarUsuarioEmailDuplicadoRetorna409() throws Exception {
        String json = """
            {
              "nome": "Outro Admin",
              "email": "admin@sentinela.com",
              "senha": "outrasenha123"
            }
            """;
        mvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isConflict());
    }

    @Test
    @Order(5)
    void cadastrarUsuarioSemSenhaRetorna400() throws Exception {
        String json = """
            {
              "nome": "Sem Senha",
              "email": "semsenha@sentinela.com"
            }
            """;
        mvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest());
    }

    @Test
    @Order(6)
    void cadastrarUsuarioEmailInvalidoRetorna400() throws Exception {
        String json = """
            {
              "nome": "Email Inválido",
              "email": "nao-e-email",
              "senha": "senha123"
            }
            """;
        mvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.email").exists());
    }

    @Test
    @Order(7)
    void cadastrarUsuarioSemNomeRetorna400() throws Exception {
        String json = """
            {
              "email": "valid@sentinela.com",
              "senha": "senha123"
            }
            """;
        mvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.nome").value("nome é obrigatório"));
    }
}
