package br.edu.ifpe.ubsaude

import android.app.Activity
import androidx.test.platform.app.InstrumentationRegistry
import androidx.lifecycle.ViewModelStore
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.util.concurrent.FutureTask
import java.util.concurrent.TimeUnit
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4

@RunWith(AndroidJUnit4::class)
class AutenticacaoViewModelTest {
    private val viewModelStore = ViewModelStore()

    @After
    fun limparViewModels() {
        viewModelStore.clear()
    }

    @Test
    fun publishesUserFromRepositorySession() = executarNoWorker {
        val usuario = UsuarioAutenticado("uid-123", "Ana", "ana@example.com")
        val viewModel = criarViewModel(FakeAutenticacaoRepository(usuario))

        assertEquals(usuario, viewModel.estado.value.usuario)
    }

    @Test
    fun cancellingGoogleSignInDoesNotBecomeAnError() = executarNoWorker {
        val repository = FakeAutenticacaoRepository(null).apply {
            resultadoEntrar = ResultadoAutenticacao.Cancelado
        }
        val viewModel = criarViewModel(repository)

        viewModel.entrar(criarActivity())
        repository.entradaIniciada.await()
        aguardar(viewModel) { !it.processando }

        assertNull(viewModel.estado.value.erro)
    }

    @Test
    fun reportsSignInFailureAndClearsSessionOnSignOut() = executarNoWorker {
        val repository = FakeAutenticacaoRepository(
            UsuarioAutenticado("uid-123", "Ana", "ana@example.com")
        ).apply {
            resultadoEntrar = ResultadoAutenticacao.Falha(FalhaAutenticacao.SEM_INTERNET)
        }
        val viewModel = criarViewModel(repository)

        viewModel.entrar(criarActivity())
        aguardar(viewModel) { !it.processando && it.erro != null }
        assertEquals(FalhaAutenticacao.SEM_INTERNET, viewModel.estado.value.erro)

        viewModel.sair()
        aguardar(viewModel) { !it.processando && it.usuario == null }
        assertNull(viewModel.estado.value.usuario)
    }

    private fun criarViewModel(repository: FakeAutenticacaoRepository) =
        AutenticacaoViewModel(repository).also {
            viewModelStore.put("autenticacao", it)
        }

    private fun criarActivity(): Activity {
        var activity: Activity? = null
        InstrumentationRegistry.getInstrumentation().runOnMainSync {
            activity = Activity()
        }
        return checkNotNull(activity)
    }

    private suspend fun aguardar(
        viewModel: AutenticacaoViewModel,
        predicate: (EstadoAutenticacao) -> Boolean
    ): EstadoAutenticacao = withTimeout(5_000) {
        viewModel.estado.first(predicate)
    }

    private fun executarNoWorker(teste: suspend () -> Unit) {
        val task = FutureTask<Unit> { runBlocking { teste() } }
        Thread(task, "AutenticacaoViewModelTest").start()
        task.get(15, TimeUnit.SECONDS)
    }

    private class FakeAutenticacaoRepository(
        usuarioInicial: UsuarioAutenticado?
    ) : AutenticacaoRepository {
        override val usuario = MutableStateFlow(usuarioInicial)
        override val configurada = true
        val entradaIniciada = CompletableDeferred<Unit>()
        var resultadoEntrar: ResultadoAutenticacao = ResultadoAutenticacao.Sucesso

        override suspend fun entrar(activity: Activity): ResultadoAutenticacao {
            entradaIniciada.complete(Unit)
            return resultadoEntrar
        }

        override suspend fun sair(): ResultadoAutenticacao {
            usuario.value = null
            return ResultadoAutenticacao.Sucesso
        }
    }
}
