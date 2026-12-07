package br.edu.ifpe.ubsaude

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

enum class StatusDiaDisponibilidade {
    DISPONIVEL,
    SEM_ATENDIMENTO,
    PASSADO,
    DATA_BLOQUEADA,
    SEM_HORARIOS_LIVRES
}

enum class StatusHorarioDisponibilidade {
    LIVRE,
    OCUPADO,
    BLOQUEADO
}

data class HorarioDisponivel(
    val horario: String,
    val status: StatusHorarioDisponibilidade
)

data class DiaDisponibilidade(
    val data: String,
    val status: StatusDiaDisponibilidade,
    val horarios: List<HorarioDisponivel>
)

data class RegraDisponibilidade(
    val diasSemana: Set<Int>,
    val horarios: List<String>,
    val datasBloqueadas: Set<String> = emptySet()
)

/**
 * Núcleo configurável da simulação de disponibilidade da UBS.
 * Estes horários são demonstrativos e não representam confirmação oficial da unidade.
 */
object DisponibilidadeUbs {
    private val regrasDemonstrativas = mapOf(
        "Clínico Geral" to RegraDisponibilidade(
            diasSemana = setOf(Calendar.MONDAY, Calendar.TUESDAY, Calendar.WEDNESDAY, Calendar.THURSDAY, Calendar.FRIDAY),
            horarios = gerarHorarios("08:00", "11:30", 30) + gerarHorarios("13:00", "16:30", 30)
        ),
        "Odontologia" to RegraDisponibilidade(
            diasSemana = setOf(Calendar.TUESDAY, Calendar.THURSDAY),
            horarios = gerarHorarios("09:00", "16:00", 30)
        ),
        "Vacinação" to RegraDisponibilidade(
            diasSemana = setOf(Calendar.MONDAY, Calendar.TUESDAY, Calendar.WEDNESDAY, Calendar.THURSDAY, Calendar.FRIDAY),
            horarios = gerarHorarios("08:00", "11:30", 30) + gerarHorarios("13:00", "16:30", 30)
        ),
        "Pré-Natal" to RegraDisponibilidade(
            diasSemana = setOf(Calendar.WEDNESDAY),
            horarios = gerarHorarios("08:00", "11:30", 30)
        )
    )

    val configuracao: Map<String, RegraDisponibilidade> = regrasDemonstrativas

    fun horarioEstaLivre(horario: String, horarios: List<HorarioDisponivel>): Boolean =
        horarios.any {
            it.horario == horario && it.status == StatusHorarioDisponibilidade.LIVRE
        }

    fun consultarDia(
        servico: String,
        data: String,
        agendamentos: List<Agendamento>,
        hoje: Calendar = Calendar.getInstance()
    ): DiaDisponibilidade {
        val calendar = converterData(data) ?: return DiaDisponibilidade(
            data,
            StatusDiaDisponibilidade.DATA_BLOQUEADA,
            emptyList()
        )

        if (calcularDiferencaEmDias(calendar, hoje) < 0) {
            return DiaDisponibilidade(data, StatusDiaDisponibilidade.PASSADO, emptyList())
        }

        val regra = regrasDemonstrativas[servico]
            ?: return DiaDisponibilidade(data, StatusDiaDisponibilidade.SEM_ATENDIMENTO, emptyList())

        if (data in regra.datasBloqueadas) {
            return DiaDisponibilidade(data, StatusDiaDisponibilidade.DATA_BLOQUEADA, emptyList())
        }

        if (calendar.get(Calendar.DAY_OF_WEEK) !in regra.diasSemana) {
            return DiaDisponibilidade(data, StatusDiaDisponibilidade.SEM_ATENDIMENTO, emptyList())
        }

        val horarios = regra.horarios.map { horario ->
            val ocupado = agendamentos.any {
                it.data == data &&
                    it.horario == horario &&
                    it.servico == servico
            }
            HorarioDisponivel(
                horario,
                if (ocupado) StatusHorarioDisponibilidade.OCUPADO else StatusHorarioDisponibilidade.LIVRE
            )
        }

        val status = if (horarios.isNotEmpty() && horarios.all { it.status != StatusHorarioDisponibilidade.LIVRE }) {
            StatusDiaDisponibilidade.SEM_HORARIOS_LIVRES
        } else {
            StatusDiaDisponibilidade.DISPONIVEL
        }
        return DiaDisponibilidade(data, status, horarios)
    }

    fun consultarPeriodo(
        servico: String,
        quantidadeDias: Int,
        agendamentos: List<Agendamento>,
        hoje: Calendar = Calendar.getInstance()
    ): List<DiaDisponibilidade> {
        val primeiroDia = hojeNormalizado(hoje)
        return (0 until quantidadeDias).map { deslocamento ->
            val dia = primeiroDia.clone() as Calendar
            dia.add(Calendar.DAY_OF_MONTH, deslocamento)
            consultarDia(
                servico,
                formatarData(dia),
                agendamentos,
                hojeNormalizado(hoje)
            )
        }
    }

    fun formatarData(data: Calendar): String {
        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.ROOT)
        return formato.format(data.time)
    }

    fun converterData(data: String): Calendar? {
        if (!data.matches(Regex("\\d{2}/\\d{2}/\\d{4}"))) return null
        return try {
            val formato = SimpleDateFormat("dd/MM/yyyy", Locale.ROOT).apply { isLenient = false }
            val parsed = formato.parse(data) ?: return null
            Calendar.getInstance(Locale.ROOT).apply {
                time = parsed
                limparHorario()
            }
        } catch (_: ParseException) {
            null
        }
    }

    private fun gerarHorarios(inicio: String, fim: String, intervaloMinutos: Int): List<String> {
        val formato = SimpleDateFormat("HH:mm", Locale.ROOT)
        val inicioPartes = inicio.split(":").mapNotNull { it.toIntOrNull() }
        val fimPartes = fim.split(":").mapNotNull { it.toIntOrNull() }
        if (inicioPartes.size != 2 || fimPartes.size != 2) return emptyList()

        val inicioCal = Calendar.getInstance(Locale.ROOT)
        inicioCal.clear()
        inicioCal.set(Calendar.HOUR_OF_DAY, inicioPartes[0])
        inicioCal.set(Calendar.MINUTE, inicioPartes[1])

        val fimCal = Calendar.getInstance(Locale.ROOT)
        fimCal.clear()
        fimCal.set(Calendar.HOUR_OF_DAY, fimPartes[0])
        fimCal.set(Calendar.MINUTE, fimPartes[1])
        val horarios = mutableListOf<String>()
        while (inicioCal.timeInMillis <= fimCal.timeInMillis) {
            horarios.add(formato.format(inicioCal.time))
            inicioCal.add(Calendar.MINUTE, intervaloMinutos)
        }
        return horarios
    }

    private fun hojeNormalizado(hoje: Calendar): Calendar =
        (hoje.clone() as Calendar).apply { limparHorario() }

    private fun calcularDiferencaEmDias(data: Calendar, hoje: Calendar): Int {
        val normalizada = hojeNormalizado(hoje)
        val dataDia = data.get(Calendar.YEAR) * 10000 +
            (data.get(Calendar.MONTH) + 1) * 100 +
            data.get(Calendar.DAY_OF_MONTH)
        val hojeDia = normalizada.get(Calendar.YEAR) * 10000 +
            (normalizada.get(Calendar.MONTH) + 1) * 100 +
            normalizada.get(Calendar.DAY_OF_MONTH)
        return if (dataDia < hojeDia) -1 else if (dataDia > hojeDia) 1 else 0
    }

    private fun Calendar.limparHorario() {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
}
