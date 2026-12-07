package br.edu.ifpe.ubsaude

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

class DisponibilidadeUbsTest {
    private fun data(ano: Int, mes: Int, dia: Int): Calendar =
        Calendar.getInstance().apply {
            clear()
            set(ano, mes - 1, dia)
        }

    @Test
    fun identificaDiaComHorariosDisponiveis() {
        val resultado = DisponibilidadeUbs.consultarDia(
            "Clínico Geral",
            "04/11/2026",
            emptyList(),
            data(2026, 11, 1)
        )
        assertEquals(StatusDiaDisponibilidade.DISPONIVEL, resultado.status)
        assertTrue(resultado.horarios.any { it.status == StatusHorarioDisponibilidade.LIVRE })
    }

    @Test
    fun identificaDiaSemAtendimento() {
        val resultado = DisponibilidadeUbs.consultarDia(
            "Odontologia",
            "01/11/2026",
            emptyList(),
            data(2026, 10, 1)
        )
        assertEquals(StatusDiaDisponibilidade.SEM_ATENDIMENTO, resultado.status)
    }

    @Test
    fun identificaDiaSemHorariosLivres() {
        val agendamentos = DisponibilidadeUbs.configuracao.getValue("Clínico Geral").horarios.map { horario ->
            Agendamento(
                nome = "Paciente",
                data = "02/11/2026",
                cartaoSUS = "123456789012345",
                horario = horario,
                servico = "Clínico Geral"
            )
        }
        val resultado = DisponibilidadeUbs.consultarDia(
            "Clínico Geral",
            "02/11/2026",
            agendamentos,
            data(2026, 11, 1)
        )
        assertEquals(StatusDiaDisponibilidade.SEM_HORARIOS_LIVRES, resultado.status)
    }

    @Test
    fun bloqueiaHorarioOcupado() {
        val ocupacao = Agendamento(
            nome = "Ana",
            data = "03/11/2026",
            cartaoSUS = "123456789012345",
            horario = "09:00",
            servico = "Clínico Geral"
        )
        val resultado = DisponibilidadeUbs.consultarDia(
            "Clínico Geral",
            "03/11/2026",
            listOf(ocupacao),
            data(2026, 11, 1)
        )
        assertEquals(
            StatusHorarioDisponibilidade.OCUPADO,
            resultado.horarios.first { it.horario == "09:00" }.status
        )
    }

    @Test
    fun acceptsOnlyExactlyMatchingFreeSlots() {
        val horarios = listOf(
            HorarioDisponivel("09:00", StatusHorarioDisponibilidade.LIVRE),
            HorarioDisponivel("09:30", StatusHorarioDisponibilidade.OCUPADO)
        )

        assertTrue(DisponibilidadeUbs.horarioEstaLivre("09:00", horarios))
        assertEquals(false, DisponibilidadeUbs.horarioEstaLivre("09:15", horarios))
        assertEquals(false, DisponibilidadeUbs.horarioEstaLivre("09:30", horarios))
    }

    @Test
    fun bloqueiaDatasPassadas() {
        val resultado = DisponibilidadeUbs.consultarDia(
            "Vacinação",
            "01/11/2026",
            emptyList(),
            data(2026, 11, 2)
        )
        assertEquals(StatusDiaDisponibilidade.PASSADO, resultado.status)
    }

    @Test
    fun separaRegrasPorServico() {
        val hoje = data(2026, 11, 1)
        val odontologia = DisponibilidadeUbs.consultarDia("Odontologia", "03/11/2026", emptyList(), hoje)
        val preNatal = DisponibilidadeUbs.consultarDia("Pré-Natal", "04/11/2026", emptyList(), hoje)

        assertEquals(StatusDiaDisponibilidade.DISPONIVEL, odontologia.status)
        assertEquals(StatusDiaDisponibilidade.DISPONIVEL, preNatal.status)
    }

    @Test
    fun consultaPeriodoAtualizaAposAgendamento() {
        val hoje = data(2026, 11, 1)
        val periodoSemRegistro = DisponibilidadeUbs.consultarPeriodo(
            "Clínico Geral",
            7,
            emptyList(),
            hoje
        )
        val horarios = periodoSemRegistro.first { it.status == StatusDiaDisponibilidade.DISPONIVEL }.horarios
        val horarioLivre = horarios.first { it.status == StatusHorarioDisponibilidade.LIVRE }.horario
        val dataDisponivel = periodoSemRegistro.first { it.status == StatusDiaDisponibilidade.DISPONIVEL }.data
        val periodoComRegistro = DisponibilidadeUbs.consultarPeriodo(
            "Clínico Geral",
            7,
            listOf(
                Agendamento(
                    nome = "Ana",
                    data = dataDisponivel,
                    cartaoSUS = "123456789012345",
                    horario = horarioLivre,
                    servico = "Clínico Geral"
                )
            ),
            hoje
        )
        val diaAtualizado = periodoComRegistro.first { it.data == dataDisponivel }
        assertEquals(
            StatusHorarioDisponibilidade.OCUPADO,
            diaAtualizado.horarios.first { it.horario == horarioLivre }.status
        )
    }
}
