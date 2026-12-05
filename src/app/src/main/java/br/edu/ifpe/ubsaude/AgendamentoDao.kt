package br.edu.ifpe.ubsaude

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

/**
 * Fronteira de Arquivo: Operações locais de persistência para Agendamento.
 */
@Dao
interface AgendamentoDao {
    // Insere o agendamento e retorna o identificador gerado pelo Room.
    @Insert
    suspend fun inserir(agendamento: Agendamento): Long

    // Observa os agendamentos mais recentes primeiro.
    @Query("SELECT * FROM Agendamento ORDER BY id DESC")
    fun listar(): Flow<List<Agendamento>>

    @Query("SELECT * FROM AgendamentoRascunho WHERE id = 1")
    fun observarRascunho(): Flow<AgendamentoRascunho?>

    @Upsert
    suspend fun salvarRascunho(rascunho: AgendamentoRascunho)

    @Query("DELETE FROM AgendamentoRascunho WHERE id = 1")
    suspend fun apagarRascunho()

    @Transaction
    suspend fun confirmar(agendamento: Agendamento): Long {
        val id = inserir(agendamento)
        apagarRascunho()
        return id
    }
}
