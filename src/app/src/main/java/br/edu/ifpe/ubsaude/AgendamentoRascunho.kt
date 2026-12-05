package br.edu.ifpe.ubsaude

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "AgendamentoRascunho")
data class AgendamentoRascunho(
    @PrimaryKey val id: Int = 1,
    val nomePaciente: String = "",
    val cartaoSUS: String = "",
    val data: String = "",
    val horario: String = "",
    val servico: String = "",
    val pacienteEhResponsavel: Boolean = true
)
