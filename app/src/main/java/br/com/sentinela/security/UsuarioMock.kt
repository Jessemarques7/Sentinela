package br.com.sentinela.security

/**
 * Usuário mockado simulando um registro persistido no banco de dados.
 * A senha é guardada apenas como HASH (nunca em texto puro).
 *
 * Credenciais de demonstração:
 *   e-mail: admin@sentinela.com
 *   senha:  sentinela123
 */
object UsuarioMock {

    const val nome = "Equipe Sentinela"
    const val email = "admin@sentinela.com"
    const val funcao = "Operador de Monitoramento"

    // SHA-256 de (SALT + "sentinela123")
    const val senhaHash = "58974c1dbb36616b858821f2ccab38dd4a292015c65dde9ec25108be87a22676"

    fun autentica(emailDigitado: String, senhaDigitada: String): Boolean {
        return emailDigitado.trim().equals(email, ignoreCase = true) &&
            Seguranca.hashSenha(senhaDigitada) == senhaHash
    }
}
