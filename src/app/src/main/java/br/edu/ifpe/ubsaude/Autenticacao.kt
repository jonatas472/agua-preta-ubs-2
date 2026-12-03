package br.edu.ifpe.ubsaude

import android.app.Activity
import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.tasks.await
import java.io.IOException

data class UsuarioAutenticado(
    val id: String,
    val nome: String?,
    val email: String?
)

enum class FalhaAutenticacao {
    CONFIGURACAO,
    SEM_INTERNET,
    GENERICA
}

sealed interface ResultadoAutenticacao {
    data object Sucesso : ResultadoAutenticacao
    data object Cancelado : ResultadoAutenticacao
    data class Falha(val motivo: FalhaAutenticacao) : ResultadoAutenticacao
}

interface AutenticacaoRepository {
    val usuario: StateFlow<UsuarioAutenticado?>
    val configurada: Boolean
    suspend fun entrar(activity: Activity): ResultadoAutenticacao
    suspend fun sair(): ResultadoAutenticacao
}

class FirebaseAutenticacaoRepository(context: Context) : AutenticacaoRepository {
    private val app = FirebaseApp.getApps(context).firstOrNull()
        ?: FirebaseApp.initializeApp(context.applicationContext)
    private val auth = app?.let(FirebaseAuth::getInstance)
    private val credentialManager = CredentialManager.create(context.applicationContext)
    private val webClientId = context.getStringResourceOrNull("default_web_client_id")
    private val mutableUsuario = MutableStateFlow(auth?.currentUser?.toUsuarioAutenticado())

    override val usuario: StateFlow<UsuarioAutenticado?> = mutableUsuario
    override val configurada: Boolean = auth != null && !webClientId.isNullOrBlank()

    init {
        auth?.addAuthStateListener { firebaseAuth ->
            mutableUsuario.value = firebaseAuth.currentUser?.toUsuarioAutenticado()
        }
    }

    override suspend fun entrar(activity: Activity): ResultadoAutenticacao {
        val firebaseAuth = auth
            ?: return ResultadoAutenticacao.Falha(FalhaAutenticacao.CONFIGURACAO)
        val clientId = webClientId?.takeIf(String::isNotBlank)
            ?: return ResultadoAutenticacao.Falha(FalhaAutenticacao.CONFIGURACAO)

        return try {
            val googleOption = GetGoogleIdOption.Builder()
                .setServerClientId(clientId)
                .setFilterByAuthorizedAccounts(false)
                .setAutoSelectEnabled(false)
                .build()
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleOption)
                .build()
            val credential = credentialManager.getCredential(activity, request).credential
            if (credential !is CustomCredential ||
                credential.type != GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {
                return ResultadoAutenticacao.Falha(FalhaAutenticacao.GENERICA)
            }

            val googleCredential = GoogleIdTokenCredential.createFrom(credential.data)
            val firebaseCredential =
                GoogleAuthProvider.getCredential(googleCredential.idToken, null)
            firebaseAuth.signInWithCredential(firebaseCredential).await()
            ResultadoAutenticacao.Sucesso
        } catch (_: GetCredentialCancellationException) {
            ResultadoAutenticacao.Cancelado
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: FirebaseNetworkException) {
            ResultadoAutenticacao.Falha(FalhaAutenticacao.SEM_INTERNET)
        } catch (exception: IOException) {
            ResultadoAutenticacao.Falha(FalhaAutenticacao.SEM_INTERNET)
        } catch (exception: GetCredentialException) {
            ResultadoAutenticacao.Falha(FalhaAutenticacao.GENERICA)
        } catch (exception: Exception) {
            ResultadoAutenticacao.Falha(FalhaAutenticacao.GENERICA)
        }
    }

    override suspend fun sair(): ResultadoAutenticacao {
        val firebaseAuth = auth
            ?: return ResultadoAutenticacao.Falha(FalhaAutenticacao.CONFIGURACAO)
        firebaseAuth.signOut()
        mutableUsuario.value = null

        return try {
            credentialManager.clearCredentialState(ClearCredentialStateRequest())
            ResultadoAutenticacao.Sucesso
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            ResultadoAutenticacao.Falha(FalhaAutenticacao.GENERICA)
        }
    }

    private fun Context.getStringResourceOrNull(name: String): String? {
        val resourceId = resources.getIdentifier(name, "string", packageName)
        return if (resourceId == 0) null else getString(resourceId)
    }

    private fun com.google.firebase.auth.FirebaseUser.toUsuarioAutenticado() =
        UsuarioAutenticado(uid, displayName, email)
}
