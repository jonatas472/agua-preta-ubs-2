package br.edu.ifpe.ubsaude

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collect
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone


/**
 * Telas do Protótipo UBS+ v2 - Edição Final Strict (Fundo Branco / Letras Pretas)
 * Garantindo consistência absoluta com o design: https://ubs-patient-path.lovable.app
 * 
 * PADRONIZAÇÃO REALIZADA:
 * 1. Todas as telas com fundo Color.White.
 * 2. Todas as letras em Color.Black (inclusive botões).
 * 3. Uso de GreenLight como fundo de botões para manter legibilidade das letras pretas.
 */

// --- TELA PRINCIPAL (HOME) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    estadoAgendamentos: UiState<List<Agendamento>>,
    onTentarNovamente: () -> Unit,
    onOpenDrawer: () -> Unit
) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_ubs),
                            contentDescription = "Logo UBS+",
                            modifier = Modifier.height(36.dp).background(Color.White)
                        )
                        Text(
                            stringResource(R.string.header_location),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Black
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onOpenDrawer) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.Black)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Notificações */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notificações", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Card de Próximo Agendamento
            NextAppointmentCard(estadoAgendamentos, onTentarNovamente)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.menu_title),
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            // Botão Principal: Agendar (Verde Claro com letras Pretas)
            ActionButtonBig(
                text = stringResource(R.string.btn_schedule),
                icon = Icons.Default.DateRange,
                onClick = { navController.navigate("agendamento") }
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionButtonSmall(
                    text = stringResource(R.string.btn_services),
                    icon = Icons.AutoMirrored.Filled.List,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate("servicos") }
                )
                ActionButtonSmall(
                    text = stringResource(R.string.btn_accessibility),
                    icon = Icons.Default.Settings,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate("acessibilidade") }
                )
            }
        }
    }
}

@Composable
fun NextAppointmentCard(
    estadoAgendamentos: UiState<List<Agendamento>>,
    onTentarNovamente: () -> Unit
) {
    UbsCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(R.string.next_schedule),
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Icon(Icons.Default.DateRange, contentDescription = null, tint = accessiblePrimaryColor())
            }
            Spacer(modifier = Modifier.height(12.dp))
            when (estadoAgendamentos) {
                UiState.Carregando -> Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp).testTag("home_loading_indicator")
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(stringResource(R.string.loading_appointments), color = Color.Black)
                }
                UiState.Vazio -> Text(
                    stringResource(R.string.no_schedules),
                    color = Color.Black,
                    fontSize = 14.sp
                )
                is UiState.Erro -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        stringResource(estadoAgendamentos.mensagemRecurso),
                        color = MaterialTheme.colorScheme.error
                    )
                    OutlinedButton(onClick = onTentarNovamente) {
                        Text(stringResource(R.string.btn_retry))
                    }
                }
                is UiState.Sucesso -> {
                    val agendamento = estadoAgendamentos.dados.firstOrNull()
                    if (agendamento == null) {
                        Text(stringResource(R.string.no_schedules), color = Color.Black, fontSize = 14.sp)
                    } else {
                        Text(
                            stringResource(R.string.appointment_patient, agendamento.nome),
                            color = Color.Black,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            stringResource(R.string.appointment_service, agendamento.servico),
                            color = Color.Black,
                            fontSize = 14.sp
                        )
                        Text(
                            stringResource(R.string.appointment_date_time, agendamento.data, agendamento.horario),
                            color = Color.Black,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ActionButtonBig(text: String, icon: ImageVector, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(72.dp),
        color = accessibleButtonColor(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, accessiblePrimaryColor())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically, 
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(32.dp), tint = accessiblePrimaryColor())
            Spacer(modifier = Modifier.width(16.dp))
            Text(text, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.weight(1f))
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.Black)
        }
    }
}

@Composable
fun ActionButtonSmall(text: String, icon: ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(110.dp),
        color = Color.White,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color.LightGray)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Icon(icon, contentDescription = null, tint = accessiblePrimaryColor(), modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.height(12.dp))
            Text(text, fontWeight = FontWeight.Bold, fontSize = 14.sp, lineHeight = 18.sp, color = Color.Black)
        }
    }
}

// --- TELA DE AGENDAMENTO ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleScreen(
    navController: NavController,
    agendamentoViewModel: AgendamentoViewModel,
    servicos: List<Servico>,
    carregandoServicos: Boolean,
    erroAoCarregarServicos: Boolean,
    usuarioResponsavel: UsuarioAutenticado?
) {
    var menuServicosAberto by remember { mutableStateOf(false) }
    var confirmarDescarte by remember { mutableStateOf(false) }
    var calendarioAberto by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val rascunho by agendamentoViewModel.rascunho.collectAsState()
    val rascunhoPronto by agendamentoViewModel.rascunhoPronto.collectAsState()
    val erroRascunho by agendamentoViewModel.erroRascunho.collectAsState()
    val estado by agendamentoViewModel.estado.collectAsState()
    val disponibilidadeDia by agendamentoViewModel.disponibilidadeDia.collectAsState()
    val agendamentos by agendamentoViewModel.agendamentos.collectAsState()
    val hojeUtc = lembrarInicioDoDiaUtc()
    val selectableDates = remember(rascunho.servico, agendamentos) {
        object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                if (utcTimeMillis < hojeUtc || rascunho.servico.isBlank()) return false
                val data = formatarDataUtc(utcTimeMillis)
                val dia = DisponibilidadeUbs.consultarDia(
                    servico = rascunho.servico,
                    data = data,
                    agendamentos = agendamentos
                )
                return dia.status == StatusDiaDisponibilidade.DISPONIVEL
            }

            override fun isSelectableYear(year: Int): Boolean =
                year >= Calendar.getInstance().get(Calendar.YEAR)
        }
    }
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = hojeUtc,
        selectableDates = selectableDates
    )
    val dataSelecionadaDisponivel = datePickerState.selectedDateMillis
        ?.let(selectableDates::isSelectableDate) == true
    val horariosDaDataSelecionada = disponibilidadeDia?.horarios.orEmpty()
    val horarioSelecionadoDisponivel =
        DisponibilidadeUbs.horarioEstaLivre(rascunho.horario, horariosDaDataSelecionada)

    LaunchedEffect(agendamentoViewModel) {
        agendamentoViewModel.limparResultado()
        agendamentoViewModel.estado.collect { resultado ->
            if (resultado.agendamentoSalvo != null) {
                navController.navigate("confirmacao") {
                    launchSingleTop = true
                }
            }
        }
    }
    LaunchedEffect(rascunho.servico, rascunho.data) {
        if (rascunho.servico.isNotBlank() && rascunho.data.isNotBlank()) {
            agendamentoViewModel.atualizarDisponibilidade(
                servico = rascunho.servico,
                data = rascunho.data
            )
        }
    }

    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.btn_schedule), fontWeight = FontWeight.Bold, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color.White)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { focusManager.clearFocus() })
                }
                .verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(stringResource(R.string.schedule_description), color = Color.Black)
            if (!rascunhoPronto) CircularProgressIndicator()
            if (erroRascunho) {
                Text(stringResource(R.string.error_appointment_draft), color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = rascunho.nomePaciente,
                onValueChange = {
                    agendamentoViewModel.atualizarRascunho { draft ->
                        draft.copy(nomePaciente = it)
                    }
                },
                label = { Text(stringResource(R.string.label_name), color = Color.Black) },
                placeholder = { Text(stringResource(R.string.placeholder_name)) },
                modifier = Modifier.fillMaxWidth(),
                enabled = rascunhoPronto && !estado.salvando,
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedBorderColor = accessiblePrimaryColor(),
                    unfocusedBorderColor = Color.LightGray,
                    focusedLabelColor = Color.Black,
                    unfocusedLabelColor = Color.Black
                ),
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = accessiblePrimaryColor()) }
            )
            
            OutlinedTextField(
                value = rascunho.cartaoSUS,
                onValueChange = {
                    val cartaoSUS = it.filter(Char::isDigit).take(15)
                    agendamentoViewModel.atualizarRascunho { draft ->
                        draft.copy(cartaoSUS = cartaoSUS)
                    }
                },
                label = { Text(stringResource(R.string.label_sus), color = Color.Black) },
                placeholder = { Text(stringResource(R.string.placeholder_sus)) },
                modifier = Modifier.fillMaxWidth(),
                enabled = rascunhoPronto && !estado.salvando,
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { focusManager.clearFocus() }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black, 
                    unfocusedTextColor = Color.Black,
                    focusedLabelColor = Color.Black,
                    unfocusedLabelColor = Color.Black
                ),
                leadingIcon = { Icon(Icons.Default.AccountBox, contentDescription = null, tint = accessiblePrimaryColor()) }
            )

            val descricaoCampoData = stringResource(
                R.string.select_date_accessibility,
                rascunho.data.ifBlank { stringResource(R.string.label_date) }
            )
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = rascunho.data,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(stringResource(R.string.label_date), color = Color.Black) },
                    placeholder = { Text(stringResource(R.string.date_picker_placeholder)) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = rascunhoPronto && !estado.salvando,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.Black
                    ),
                    leadingIcon = {
                        Icon(
                            Icons.Default.DateRange,
                            contentDescription = null,
                            tint = accessiblePrimaryColor()
                        )
                    },
                    trailingIcon = {
                        Icon(
                            Icons.Default.ArrowDropDown,
                            contentDescription = null,
                            tint = accessiblePrimaryColor()
                        )
                    }
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable(
                            enabled = rascunhoPronto && !estado.salvando,
                            role = Role.Button,
                            onClick = { calendarioAberto = true }
                        )
                        .testTag("appointment_date_field")
                        .semantics {
                            contentDescription = descricaoCampoData
                        }
                )
            }

            CampoHorarioAgendamento(
                horario = rascunho.horario,
                horarios = horariosDaDataSelecionada,
                enabled = rascunhoPronto && !estado.salvando,
                onHorarioSelecionado = { horario ->
                    agendamentoViewModel.atualizarRascunho { draft ->
                        draft.copy(horario = horario)
                    }
                }
            )
            if (rascunho.horario.isNotBlank() && !horarioSelecionadoDisponivel) {
                Text(
                    stringResource(R.string.time_not_available),
                    color = MaterialTheme.colorScheme.error
                )
            }
            if (rascunho.data.isBlank()) {
                Text(
                    stringResource(R.string.time_picker_select_date),
                    color = Color.Black
                )
            } else if (
                horariosDaDataSelecionada.isEmpty() ||
                horariosDaDataSelecionada.all { it.status != StatusHorarioDisponibilidade.LIVRE }
            ) {
                Text(
                    stringResource(R.string.no_available_times),
                    color = MaterialTheme.colorScheme.error
                )
            } else {
                Text(
                    stringResource(R.string.available_times),
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    horariosDaDataSelecionada.forEach { opcao ->
                        val selecionado = rascunho.horario == opcao.horario
                        FilterChip(
                            selected = selecionado,
                            enabled = opcao.status == StatusHorarioDisponibilidade.LIVRE &&
                                rascunhoPronto && !estado.salvando,
                            onClick = {
                                agendamentoViewModel.atualizarRascunho { draft ->
                                    draft.copy(horario = opcao.horario)
                                }
                            },
                            label = { Text(opcao.horario) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = accessibleButtonColor(),
                                selectedLabelColor = Color.Black,
                                disabledContainerColor = Color(0xFFE0E0E0),
                                disabledLabelColor = Color.DarkGray
                            )
                        )
                    }
                }
            }

            Box {
                OutlinedTextField(
                    value = rascunho.servico,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(stringResource(R.string.label_service), color = Color.Black) },
                    modifier = Modifier.fillMaxWidth().clickable {
                        if (rascunhoPronto && !estado.salvando) menuServicosAberto = true
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedBorderColor = accessiblePrimaryColor(),
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.Black
                    ),
                    leadingIcon = { Icon(Icons.Default.Info, contentDescription = null, tint = accessiblePrimaryColor()) },
                    trailingIcon = {
                        IconButton(onClick = { menuServicosAberto = true }) {
                            Icon(Icons.Default.ArrowDropDown, contentDescription = stringResource(R.string.label_service))
                        }
                    }
                )
                DropdownMenu(
                    expanded = menuServicosAberto,
                    onDismissRequest = { menuServicosAberto = false }
                ) {
                    servicos.forEach { opcao ->
                        DropdownMenuItem(
                            text = { Text(opcao.nome) },
                            onClick = {
                                agendamentoViewModel.atualizarRascunho { draft ->
                                    draft.copy(
                                        servico = opcao.nome,
                                        data = if (draft.servico == opcao.nome) draft.data else "",
                                        horario = if (draft.servico == opcao.nome) draft.horario else ""
                                    )
                                }
                                menuServicosAberto = false
                            }
                        )
                    }
                }
            }

            when {
                carregandoServicos -> Text(stringResource(R.string.loading_services), color = Color.Black)
                erroAoCarregarServicos -> Text(
                    stringResource(R.string.error_loading_services),
                    color = MaterialTheme.colorScheme.error
                )
                servicos.isEmpty() -> Text(stringResource(R.string.no_services), color = Color.Black)
            }

            Text(
                "Quem será atendido?",
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = rascunho.pacienteEhResponsavel,
                    enabled = rascunhoPronto && !estado.salvando,
                    onClick = {
                        agendamentoViewModel.atualizarRascunho { draft ->
                            draft.copy(pacienteEhResponsavel = true)
                        }
                    },
                    label = { Text("Agendar para mim") }
                )
                FilterChip(
                    selected = !rascunho.pacienteEhResponsavel,
                    enabled = rascunhoPronto && !estado.salvando,
                    onClick = {
                        agendamentoViewModel.atualizarRascunho { draft ->
                            draft.copy(pacienteEhResponsavel = false)
                        }
                    },
                    label = { Text("Agendar para outra pessoa") }
                )
            }

            if (!rascunho.pacienteEhResponsavel) {
                UbsCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Responsável", fontWeight = FontWeight.Bold, color = Color.Black)
                        Text(
                            usuarioResponsavel?.nome ?: "Conta não identificada",
                            color = Color.Black
                        )
                        usuarioResponsavel?.email?.let {
                            Text(it, color = Color.Black)
                        }
                    }
                }
                UbsCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Dados do paciente", fontWeight = FontWeight.Bold, color = Color.Black)
                        Text(
                            "Preencha nome e Cartão SUS nos campos acima.",
                            color = Color.Black
                        )
                    }
                }
            }

            estado.erroValidacao?.let {
                Text(stringResource(it.recurso), color = MaterialTheme.colorScheme.error)
            }
            if (estado.erroAoSalvar) {
                Text(stringResource(R.string.error_save_appointment), color = MaterialTheme.colorScheme.error)
            }

            UbsPrimaryButton(
                onClick = {
                    agendamentoViewModel.salvar(
                        Agendamento(
                            nome = rascunho.nomePaciente.trim(),
                            data = rascunho.data,
                            cartaoSUS = rascunho.cartaoSUS,
                            horario = rascunho.horario,
                            servico = rascunho.servico,
                            responsavelUid = usuarioResponsavel?.id,
                            responsavelNome = usuarioResponsavel?.nome,
                            responsavelEmail = usuarioResponsavel?.email,
                            pacienteEhResponsavel = rascunho.pacienteEhResponsavel
                        ),
                        servicos.map { it.nome }.toSet()
                    )
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = rascunhoPronto && !estado.salvando && !carregandoServicos &&
                    !erroAoCarregarServicos && servicos.isNotEmpty()
            ) {
                Text(
                    if (estado.salvando) stringResource(R.string.appointment_saving)
                    else stringResource(R.string.btn_confirm_schedule),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            if (
                rascunho.nomePaciente.isNotBlank() || rascunho.cartaoSUS.isNotBlank() ||
                rascunho.data.isNotBlank() || rascunho.horario.isNotBlank() ||
                rascunho.servico.isNotBlank()
            ) {
                TextButton(
                    onClick = { confirmarDescarte = true },
                    enabled = rascunhoPronto && !estado.salvando,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.discard_appointment_draft))
                }
            }
        }
    }

    if (calendarioAberto) {
        DatePickerDialog(
            onDismissRequest = { calendarioAberto = false },
            confirmButton = {
                TextButton(
                    enabled = dataSelecionadaDisponivel,
                    onClick = {
                        if (dataSelecionadaDisponivel) {
                            datePickerState.selectedDateMillis?.let { millis ->
                                val data = formatarDataUtc(millis)
                                agendamentoViewModel.atualizarRascunho { draft ->
                                    draft.copy(data = data, horario = "")
                                }
                            }
                            calendarioAberto = false
                        }
                    }
                ) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                TextButton(onClick = { calendarioAberto = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                title = { Text("Selecione a data", modifier = Modifier.padding(16.dp)) },
                headline = null
            )
        }
    }

    if (confirmarDescarte) {
        AlertDialog(
            onDismissRequest = { confirmarDescarte = false },
            title = { Text(stringResource(R.string.discard_draft_title)) },
            text = { Text(stringResource(R.string.discard_draft_confirmation)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirmarDescarte = false
                        agendamentoViewModel.descartarRascunho()
                    }
                ) {
                    Text(stringResource(R.string.discard))
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmarDescarte = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CampoHorarioAgendamento(
    horario: String,
    horarios: List<HorarioDisponivel>,
    enabled: Boolean,
    onHorarioSelecionado: (String) -> Unit
) {
    var seletorAberto by remember { mutableStateOf(false) }
    val descricaoCampoHorario = stringResource(
        R.string.select_time_accessibility,
        horario.ifBlank { stringResource(R.string.label_time) }
    )
    val primeiroHorarioLivre = horarios.firstOrNull {
        it.status == StatusHorarioDisponibilidade.LIVRE
    }?.horario

    Box(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = horario,
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.label_time), color = Color.Black) },
            placeholder = { Text(stringResource(R.string.time_picker_placeholder)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = accessiblePrimaryColor(),
                unfocusedBorderColor = Color.LightGray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Black
            ),
            trailingIcon = {
                Icon(
                    Icons.Default.AccessTime,
                    contentDescription = null,
                    tint = accessiblePrimaryColor()
                )
            }
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable(
                    enabled = enabled,
                    role = Role.Button,
                    onClick = { seletorAberto = true }
                )
                .testTag("appointment_time_field")
                .semantics {
                    contentDescription = descricaoCampoHorario
                }
        )
    }

    if (seletorAberto) {
        val horarioInicial = horario.takeIf {
            DisponibilidadeUbs.horarioEstaLivre(it, horarios)
        } ?: primeiroHorarioLivre
        val partesHorario = horarioInicial?.split(":")
        val horaInicial = partesHorario?.getOrNull(0)?.toIntOrNull() ?: 0
        val minutoInicial = partesHorario?.getOrNull(1)?.toIntOrNull() ?: 0
        val timePickerState = rememberTimePickerState(
            initialHour = horaInicial,
            initialMinute = minutoInicial,
            is24Hour = true
        )
        val horarioDoRelogio = String.format(
            Locale.ROOT,
            "%02d:%02d",
            timePickerState.hour,
            timePickerState.minute
        )
        val horarioDisponivel = DisponibilidadeUbs.horarioEstaLivre(
            horarioDoRelogio,
            horarios
        )
        var tentouConfirmar by remember { mutableStateOf(false) }

        LaunchedEffect(timePickerState.hour, timePickerState.minute) {
            tentouConfirmar = false
        }

        AlertDialog(
            onDismissRequest = { seletorAberto = false },
            title = { Text(stringResource(R.string.time_picker_title)) },
            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 440.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (primeiroHorarioLivre == null) {
                        Text(
                            stringResource(
                                if (horarios.isEmpty()) {
                                    R.string.time_picker_select_date
                                } else {
                                    R.string.no_available_times
                                }
                            ),
                            color = MaterialTheme.colorScheme.error
                        )
                    } else {
                        TimePicker(state = timePickerState)
                        if (tentouConfirmar && !horarioDisponivel) {
                            Text(
                                stringResource(R.string.time_not_available),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = primeiroHorarioLivre != null,
                    onClick = {
                        if (horarioDisponivel) {
                            onHorarioSelecionado(horarioDoRelogio)
                            seletorAberto = false
                        } else {
                            tentouConfirmar = true
                        }
                    }
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { seletorAberto = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

@Composable
private fun lembrarInicioDoDiaUtc(): Long {
    val hoje = remember {
        Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }
    return hoje
}

private fun formatarDataUtc(millis: Long): String {
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.ROOT).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    return formato.format(millis)
}

// --- TELA DE CONFIRMAÇÃO ---
@Composable
fun ConfirmationScreen(navController: NavController, viewModel: AgendamentoViewModel) {
    val estado by viewModel.estado.collectAsState()
    val agendamento = estado.agendamentoSalvo
    androidx.activity.compose.BackHandler {
        viewModel.limparResultado()
        navController.popBackStack()
    }
    Column(
        modifier = Modifier.fillMaxSize().background(Color.White)
            .verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier.size(90.dp).background(Color.White, CircleShape)
                .border(2.dp, accessiblePrimaryColor(), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Check, contentDescription = null, tint = accessiblePrimaryColor(), modifier = Modifier.size(54.dp))
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(stringResource(R.string.title_confirmed), fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Text(
            stringResource(R.string.text_confirmed),
            textAlign = TextAlign.Center,
            color = Color.Black,
            fontSize = 16.sp
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        UbsCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(stringResource(R.string.card_summary), fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 18.sp)
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.LightGray)
                if (agendamento != null) {
                    Text(
                        stringResource(R.string.appointment_patient, agendamento.nome),
                        color = Color.Black,
                        fontSize = 16.sp
                    )
                    Text(
                        stringResource(R.string.appointment_sus, agendamento.cartaoSUS),
                        color = Color.Black,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        stringResource(R.string.confirmation_service, agendamento.servico),
                        color = Color.Black,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        stringResource(R.string.confirmation_date, agendamento.data),
                        color = Color.Black,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        stringResource(R.string.confirmation_time, agendamento.horario),
                        color = Color.Black,
                        fontSize = 16.sp
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        UbsPrimaryButton(
            onClick = {
                viewModel.limparResultado()
                navController.navigate("home") { popUpTo("home") { inclusive = true } }
            },
        ) {
            Text(stringResource(R.string.btn_back_home), fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}

// --- TELA DE SERVIÇOS ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServicesScreen(
    navController: NavController,
    servicos: List<Servico>,
    carregando: Boolean,
    erroAoCarregar: Boolean
) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.services_title), fontWeight = FontWeight.Bold, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color.White).padding(16.dp), 
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when {
                carregando -> item {
                    Text(stringResource(R.string.loading_services), color = Color.Black)
                }
                erroAoCarregar -> item {
                    Text(stringResource(R.string.error_loading_services), color = Color.Black)
                }
                servicos.isEmpty() -> item {
                    Text(stringResource(R.string.no_services), color = Color.Black)
                }
                else -> items(servicos) { item ->
                    UbsCard(modifier = Modifier.fillMaxWidth()) {
                        ListItem(
                            headlineContent = {
                                Text(item.nome, fontWeight = FontWeight.Bold, color = Color.Black)
                            },
                            supportingContent = {
                                Text("${item.descricao}\n${item.horario}", color = Color.Black)
                            },
                            leadingContent = {
                                Box(
                                    Modifier.size(44.dp)
                                        .background(Color.White, CircleShape)
                                        .border(1.dp, accessiblePrimaryColor(), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Info, contentDescription = null, tint = accessiblePrimaryColor())
                                }
                            },
                            colors = ListItemDefaults.colors(containerColor = Color.White)
                        )
                    }
                }
            }
        }
    }
}

// --- TELA MEUS AGENDAMENTOS ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppointmentsScreen(
    navController: NavController,
    agendamentos: List<Agendamento>,
    carregando: Boolean,
    erroAoCarregar: Boolean
) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.my_schedules_title), fontWeight = FontWeight.Bold, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color.White).padding(16.dp)
        ) {
            when {
                carregando -> Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(R.string.loading_appointments), color = Color.Black)
                }
                erroAoCarregar -> Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(R.string.error_loading_appointments), color = Color.Black)
                }
                agendamentos.isEmpty() -> Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(R.string.no_schedules), color = Color.Black)
                }
                else -> LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(agendamentos, key = { it.id }) { agendamento ->
                        UbsCard(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Text(
                                    stringResource(R.string.appointment_patient, agendamento.nome),
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                                Text(
                                    stringResource(R.string.appointment_sus, agendamento.cartaoSUS),
                                    fontSize = 12.sp,
                                    color = Color.Black
                                )
                                HorizontalDivider(Modifier.padding(vertical = 12.dp), color = Color.LightGray)
                                Text(
                                    stringResource(R.string.appointment_service, agendamento.servico),
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Black,
                                    fontSize = 16.sp
                                )
                                Text(
                                    stringResource(
                                        R.string.appointment_date_time,
                                        agendamento.data,
                                        agendamento.horario
                                    ),
                                    color = Color.Black,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }

            UbsPrimaryButton(
                onClick = { navController.navigate("agendamento") },
            ) {
                Text(stringResource(R.string.btn_schedule), fontWeight = FontWeight.Bold, color = Color.Black)
            }
        }
    }
}

// --- TELA DE PERFIL ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    ultimoAgendamento: Agendamento?,
    estadoAutenticacao: EstadoAutenticacao,
    onEntrar: () -> Unit,
    onSair: () -> Unit
) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.btn_profile), fontWeight = FontWeight.Bold, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back), tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color.White).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(120.dp).background(Color.White, CircleShape)
                    .border(2.dp, accessiblePrimaryColor(), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(80.dp), tint = accessiblePrimaryColor())
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            val usuario = estadoAutenticacao.usuario
            if (usuario != null) {
                Text(
                    usuario.nome ?: stringResource(R.string.google_account),
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
                usuario.email?.let { email ->
                    Text(email, color = Color.Black, textAlign = TextAlign.Center)
                }
                TextButton(
                    onClick = onSair,
                    enabled = !estadoAutenticacao.processando
                ) {
                    Text(stringResource(R.string.sign_out))
                }
            } else {
                if (estadoAutenticacao.configurada) {
                    Text(
                        stringResource(R.string.no_profile_data),
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )
                    Button(
                        onClick = onEntrar,
                        enabled = !estadoAutenticacao.processando
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (estadoAutenticacao.processando) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp).testTag("google_sign_in_progress"),
                                    color = Color.Black,
                                    strokeWidth = 2.dp
                                )
                            }
                            Text(
                                if (estadoAutenticacao.processando) {
                                    stringResource(R.string.google_auth_in_progress)
                                } else {
                                    stringResource(R.string.sign_in_with_google)
                                }
                            )
                        }
                    }
                } else {
                    Text(
                        stringResource(R.string.google_auth_not_configured),
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center
                    )
                }
            }
            when (estadoAutenticacao.erro) {
                FalhaAutenticacao.CONFIGURACAO -> Text(
                    stringResource(R.string.google_auth_not_configured),
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
                FalhaAutenticacao.SEM_INTERNET -> Text(
                    stringResource(R.string.google_auth_offline),
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
                FalhaAutenticacao.GENERICA -> Text(
                    stringResource(R.string.google_auth_error),
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
                null -> Unit
            }
            
            Spacer(modifier = Modifier.height(40.dp))
            
            UbsCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        stringResource(R.string.last_appointment),
                        fontWeight = FontWeight.Bold,
                        color = accessiblePrimaryColor()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        ultimoAgendamento?.let { "${it.servico} - ${it.data}" }
                            ?: stringResource(R.string.no_last_appointment),
                        color = Color.Black,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

// --- TELA DE ACESSIBILIDADE ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccessibilityScreen(
    navController: NavController,
    enlargedText: Boolean,
    onEnlargedTextChange: (Boolean) -> Unit,
    highContrast: Boolean,
    onHighContrastChange: (Boolean) -> Unit
) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.btn_accessibility), fontWeight = FontWeight.Bold, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color.White).padding(16.dp), 
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AccessibilityOption(
                text = stringResource(R.string.accessibility_enlarge_text),
                icon = Icons.Default.Edit,
                checked = enlargedText,
                onCheckedChange = onEnlargedTextChange
            )
            AccessibilityOption(
                text = stringResource(R.string.accessibility_high_contrast),
                icon = Icons.Default.Star,
                checked = highContrast,
                onCheckedChange = onHighContrastChange
            )
        }
    }
}

@Composable
fun AccessibilityOption(
    text: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth().height(72.dp),
        color = Color.White,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, accessibleBorderColor())
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = accessiblePrimaryColor())
            Spacer(modifier = Modifier.width(16.dp))
            Text(text, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f), color = Color.Black)
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(checkedThumbColor = accessiblePrimaryColor())
            )
        }
    }
}

// --- NAVEGAÇÃO ---

@Composable
fun UBSBottomNavigation(navController: NavController, currentRoute: String?) {
    NavigationBar(containerColor = Color.White, tonalElevation = 0.dp) {
        val items = listOf(
            Triple("home", stringResource(R.string.nav_home), Icons.Default.Home),
            Triple("meus_agendamentos", stringResource(R.string.nav_schedules), Icons.Default.DateRange),
            Triple("servicos", stringResource(R.string.nav_services), Icons.Default.Info),
            Triple("perfil", stringResource(R.string.nav_profile), Icons.Default.Person)
        )
        
        items.forEach { (route, label, icon) ->
            NavigationBarItem(
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, fontSize = 10.sp, color = Color.Black) },
                selected = currentRoute == route,
                onClick = {
                    if (currentRoute != route) {
                        navController.navigate(route) {
                            popUpTo("home") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = accessiblePrimaryColor(),
                    unselectedIconColor = Color.Black,
                    selectedTextColor = Color.Black,
                    unselectedTextColor = Color.Black,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
fun UBSDrawerContent(navController: NavController, onClose: () -> Unit) {
    ModalDrawerSheet(drawerContainerColor = Color.White) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(24.dp)
        ) {
            Column {
                Image(
                    painter = painterResource(id = R.drawable.logo_ubs),
                    contentDescription = "Logo UBS+",
                    modifier = Modifier.height(44.dp).background(Color.White)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Menu UBS+", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                HorizontalDivider(color = accessiblePrimaryColor(), thickness = 3.dp, modifier = Modifier.fillMaxWidth(0.2f))
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        DrawerItem("Início", Icons.Default.Home) { navController.navigate("home"); onClose() }
        DrawerItem("Agendar Consulta", Icons.Default.AddCircle) { navController.navigate("agendamento"); onClose() }
        DrawerItem("Meus Agendamentos", Icons.Default.DateRange) { navController.navigate("meus_agendamentos"); onClose() }
        DrawerItem("Serviços", Icons.AutoMirrored.Filled.List) { navController.navigate("servicos"); onClose() }
        DrawerItem("Perfil", Icons.Default.Person) { navController.navigate("perfil"); onClose() }
        DrawerItem("Acessibilidade", Icons.Default.Settings) { navController.navigate("acessibilidade"); onClose() }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Text(
            "Protótipo v2.0 - Grupo Apollo",
            modifier = Modifier.padding(24.dp),
            fontSize = 12.sp,
            color = Color.Black
        )
    }
}

@Composable
fun DrawerItem(label: String, icon: ImageVector, onClick: () -> Unit) {
    NavigationDrawerItem(
        label = { Text(label, fontWeight = FontWeight.Medium, color = Color.Black, fontSize = 16.sp) },
        selected = false,
        onClick = onClick,
        icon = { Icon(icon, contentDescription = null, tint = accessiblePrimaryColor()) },
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
        colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
    )
}
