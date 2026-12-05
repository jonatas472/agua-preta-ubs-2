package br.edu.ifpe.ubsaude

import kotlinx.coroutines.flow.Flow

/** Encaminha gravações e consultas de agendamento para a fonte Room existente. */
class AgendamentoRepository(private val agendamentoDao: AgendamentoDao) {
    val agendamentos: Flow<List<Agendamento>> = agendamentoDao.listar()
    val rascunho: Flow<AgendamentoRascunho?> = agendamentoDao.observarRascunho()

    suspend fun salvar(agendamento: Agendamento): Long = agendamentoDao.confirmar(agendamento)

    suspend fun salvarRascunho(rascunho: AgendamentoRascunho) =
        agendamentoDao.salvarRascunho(rascunho)

    suspend fun apagarRascunho() = agendamentoDao.apagarRascunho()
}