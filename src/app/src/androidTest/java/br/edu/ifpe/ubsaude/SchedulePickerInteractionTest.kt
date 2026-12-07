package br.edu.ifpe.ubsaude

import androidx.compose.ui.test.assertContentDescriptionEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.click
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.percentOffset
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.lifecycle.ViewModelStore
import androidx.navigation.compose.rememberNavController
import br.edu.ifpe.ubsaude.ui.theme.UBSTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.After
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4
import java.util.Calendar

@RunWith(AndroidJUnit4::class)
class SchedulePickerInteractionTest {
    @get:Rule
    val composeRule = createComposeRule()
    private val viewModelStore = ViewModelStore()

    @After
    fun clearViewModels() {
        viewModelStore.clear()
    }

    @Test
    fun tappingDateFieldOpensMaterialDatePicker() {
        createSchedule()

        composeRule.onNodeWithTag("appointment_date_field").performClick()

        composeRule.onNodeWithText("Selecione a data").assertIsDisplayed()
    }

    @Test
    fun tappingDateCalendarIconOpensMaterialDatePicker() {
        createSchedule()

        composeRule.onNodeWithTag("appointment_date_field").performTouchInput {
            click(percentOffset(0.08f, 0.5f))
        }

        composeRule.onNodeWithText("Selecione a data").assertIsDisplayed()
    }

    @Test
    fun tappingTimeClockIconOpensTimePicker() {
        createSchedule()

        composeRule.onNodeWithTag("appointment_time_field").performTouchInput {
            click(percentOffset(0.92f, 0.5f))
        }

        composeRule.onNodeWithText("Selecione o horário").assertIsDisplayed()
    }

    @Test
    fun tappingTimeFieldOpensClockAndConfirmsAnAvailableSlot() {
        val viewModel = createSchedule()
        val horarioLivre = DisponibilidadeUbs.consultarDia(
            "Clínico Geral",
            viewModel.rascunho.value.data,
            emptyList()
        ).horarios.first { it.status == StatusHorarioDisponibilidade.LIVRE }.horario

        composeRule.onNodeWithTag("appointment_time_field").performClick()
        composeRule.onNodeWithText("Selecione o horário").assertIsDisplayed()
        composeRule.onNodeWithText("Confirmar").performClick()

        composeRule.waitUntil(5_000) {
            viewModel.rascunho.value.horario == horarioLivre
        }
        composeRule.onNodeWithTag("appointment_time_field").assertIsDisplayed()
        composeRule.onNodeWithTag("appointment_time_field")
            .assertContentDescriptionEquals("Selecionar horário: $horarioLivre")
    }

    private fun createSchedule(): AgendamentoViewModel {
        val hoje = Calendar.getInstance()
        val dataDisponivel = DisponibilidadeUbs.consultarPeriodo(
            servico = "Clínico Geral",
            quantidadeDias = 30,
            agendamentos = emptyList(),
            hoje = hoje
        ).first { it.status == StatusDiaDisponibilidade.DISPONIVEL }.data
        val rascunhoState = MutableStateFlow<AgendamentoRascunho?>(
            AgendamentoRascunho(
                data = dataDisponivel,
                servico = "Clínico Geral"
            )
        )
        val dao = object : AgendamentoDao {
            override suspend fun inserir(agendamento: Agendamento): Long = 1L
            override fun listar(): Flow<List<Agendamento>> = MutableStateFlow(emptyList())
            override fun observarRascunho(): Flow<AgendamentoRascunho?> = rascunhoState
            override suspend fun salvarRascunho(rascunho: AgendamentoRascunho) {
                rascunhoState.value = rascunho
            }
            override suspend fun apagarRascunho() {
                rascunhoState.value = null
            }
        }
        val viewModel = AgendamentoViewModel(AgendamentoRepository(dao)).also {
            viewModelStore.put("schedule-picker", it)
        }

        composeRule.setContent {
            UBSTheme {
                ScheduleScreen(
                    navController = rememberNavController(),
                    agendamentoViewModel = viewModel,
                    servicos = listOf(
                        Servico(
                            nome = "Clínico Geral",
                            descricao = "Atendimento clínico",
                            horario = "08:00 às 16:30"
                        )
                    ),
                    carregandoServicos = false,
                    erroAoCarregarServicos = false,
                    usuarioResponsavel = null
                )
            }
        }
        composeRule.waitUntil(5_000) {
            viewModel.rascunhoPronto.value &&
                viewModel.disponibilidadeDia.value?.horarios?.isNotEmpty() == true
        }
        return viewModel
    }
}
