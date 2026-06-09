package br.com.sentinela.api.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class AuthControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void loginComCredenciaisValidasRetorna200() throws Exception {
        String json = """
            {
              "email": "admin@sentinela.com",
              "senha": "sentinela123"
            }
            """;
        mvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.mensagem").value("Login efetuado com sucesso"))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.nome").value("Admin Sentinela"))
            .andExpect(jsonPath("$.email").value("admin@sentinela.com"))
            .andExpect(jsonPath("$.perfil").value("admin"));
    }

    @Test
    void loginSenhaNaoExpoeSenhaHashNaResposta() throws Exception {
        String json = """
            {
              "email": "admin@sentinela.com",
              "senha": "sentinela123"
            }
            """;
        mvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.senha").doesNotExist())
            .andExpect(jsonPath("$.senhaHash").doesNotExist());
    }

    @Test
    void loginComSenhaErradaRetorna401() throws Exception {
        String json = """
            {
              "email": "admin@sentinela.com",
              "senha": "senhaErrada"
            }
            """;
        mvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void loginComEmailNaoCadastradoRetorna401() throws Exception {
        String json = """
            {
              "email": "naoexiste@sentinela.com",
              "senha": "qualquersenha"
            }
            """;
        mvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void loginSemEmailRetorna400() throws Exception {
        String json = """
            {
              "senha": "sentinela123"
            }
            """;
        mvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.email").exists());
    }

    @Test
    void loginSemSenhaRetorna400() throws Exception {
        String json = """
            {
              "email": "admin@sentinela.com"
            }
            """;
        mvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.senha").exists());
    }

    @Test
    void loginEmailForaDoFormatoRetorna400() throws Exception {
        String json = """
            {
              "email": "nao-e-um-email",
              "senha": "sentinela123"
            }
            """;
        mvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos.email").exists());
    }
}
