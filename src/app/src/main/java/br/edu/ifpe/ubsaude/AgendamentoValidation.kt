package br.edu.ifpe.ubsaude

import java.text.SimpleDateFormat
import java.text.ParseException
import java.util.Calendar
import java.util.Locale

/** Reúne validações independentes da interface para impedir agendamentos incompletos. */
object AgendamentoValidation {
    enum class Erro(val recurso: Int) {
        NOME(R.string.error_name_required),
        CARTAO_SUS(R.string.error_sus_invalid),
        DATA(R.string.error_date_invalid),
        HORARIO(R.string.error_time_invalid),
        SERVICO(R.string.error_service_required),
        DATA_INDISPONIVEL(R.string.error_date_unavailable),
        HORARIO_OCUPADO(R.string.error_time_occupied)
    }

    /** Retorna a primeira mensagem que explica por que o formulário não pode ser salvo. */
    fun validar(
        nome: String,
        cartaoSUS: String,
        data: String,
        horario: String,
        servico: String,
        servicosPermitidos: Set<String>
    ): Erro? {
        return when {
            nome.isBlank() -> Erro.NOME
            !cartaoSUS.matches(Regex("\\d{15}")) -> Erro.CARTAO_SUS
            !dataValida(data) -> Erro.DATA
            !horario.matches(Regex("(?:[01]\\d|2[0-3]):[0-5]\\d")) -> Erro.HORARIO
            servico !in servicosPermitidos -> Erro.SERVICO
            else -> null
        }
    }

    /** Formata até oito dígitos em DD/MM/AAAA durante a digitação. */
    fun formatarData(valor: String): String {
        val digitos = valor.filter(Char::isDigit).take(8)
        return when {
            digitos.length <= 2 -> digitos
            digitos.length <= 4 -> "${digitos.take(2)}/${digitos.drop(2)}"
            else -> "${digitos.take(2)}/${digitos.substring(2, 4)}/${digitos.drop(4)}"
        }
    }

    /** Formata até quatro dígitos em HH:MM durante a digitação. */
    fun formatarHorario(valor: String): String {
        val digitos = valor.filter(Char::isDigit).take(4)
        return if (digitos.length <= 2) digitos else "${digitos.take(2)}:${digitos.drop(2)}"
    }

    /** Confere se a data existe e não pertence ao passado. */
    fun ehDataAtualOuFutura(data: String, hoje: Calendar = Calendar.getInstance()): Boolean {
        if (!dataValida(data)) return false
        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.ROOT).apply { isLenient = false }
        val informada = formato.parse(data) ?: return false
        val inicioHoje = (hoje.clone() as Calendar).apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return !informada.before(inicioHoje.time)
    }

    /** Confere formato e existência real da data, sem aceitar dias fora do calendário. */
    private fun dataValida(data: String): Boolean {
        if (!data.matches(Regex("\\d{2}/\\d{2}/\\d{4}"))) return false
        return try {
            SimpleDateFormat("dd/MM/yyyy", Locale.ROOT).apply { isLenient = false }.parse(data) != null
        } catch (_: ParseException) {
            false
        }
    }
}