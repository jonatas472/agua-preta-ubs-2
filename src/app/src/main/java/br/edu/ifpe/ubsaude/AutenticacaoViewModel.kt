package br.edu.ifpe.ubsaude

import android.app.Activity
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EstadoAutenticacao(
    val usuario: UsuarioAutenticado? = null,
    val configurada: Boolean = false,
    val processando: Boolean = false,
    val erro: FalhaAutenticacao? = null
)

class AutenticacaoViewModel(
    private val repository: AutenticacaoRepository
) : ViewModel() {
    private val _estado = MutableStateFlow(
        EstadoAutenticacao(
            usuario = repository.usuario.value,
            configurada = repository.configurada
        )
    )
    val estado: StateFlow<EstadoAutenticacao> = _estado.asStateFlow()

    init {
        viewModelScope.launch {
            repository.usuario.collect { usuario ->
                _estado.update { it.copy(usuario = usuario) }
            }
        }
    }

    fun entrar(activity: Activity) {
        if (_estado.value.processando) return
        viewModelScope.launch {
            _estado.update { it.copy(processando = true, erro = null) }
            try {
                _estado.update { it.copy(erro = repository.entrar(activity).erroOuNulo()) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                Log.e(TAG, "Falha inesperada ao entrar com a conta Google.", exception)
                _estado.update { it.copy(erro = FalhaAutenticacao.GENERICA) }
            } finally {
                _estado.update { it.copy(processando = false) }
            }
        }
    }

    fun sair() {
        if (_estado.value.processando) return
        viewModelScope.launch {
            _estado.update { it.copy(processando = true, erro = null) }
            try {
                _estado.update { it.copy(erro = repository.sair().erroOuNulo()) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                Log.e(TAG, "Falha inesperada ao sair da conta Google.", exception)
                _estado.update { it.copy(erro = FalhaAutenticacao.GENERICA) }
            } finally {
                _estado.update { it.copy(processando = false) }
            }
        }
    }

    private fun ResultadoAutenticacao.erroOuNulo(): FalhaAutenticacao? = when (this) {
        ResultadoAutenticacao.Sucesso, ResultadoAutenticacao.Cancelado -> null
        is ResultadoAutenticacao.Falha -> motivo
    }

    private companion object {
        const val TAG = "AutenticacaoViewModel"
    }
}
