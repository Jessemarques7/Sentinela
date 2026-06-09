package br.com.sentinela.security

import android.util.Patterns
import java.security.MessageDigest

/**
 * Utilitário de segurança do app.
 *
 * Práticas aplicadas (Parte 5 - Segurança):
 *  1. Senha nunca é armazenada/comparada em texto puro — usamos hash SHA-256 (+ salt).
 *  2. Validação de entrada (e-mail e campos obrigatórios) antes de processar o login.
 *
 * Observação didática (MVP): em produção o ideal é salt único por usuário e um algoritmo
 * lento como bcrypt/Argon2. Aqui usamos SHA-256 com salt fixo apenas para a prova de conceito.
 */
object Seguranca {

    private const val SALT = "sentinela::gs2026"

    fun hashSenha(senha: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val bytes = digest.digest((SALT + senha).toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun emailValido(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    }
}
