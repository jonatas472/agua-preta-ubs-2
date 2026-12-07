package br.edu.ifpe.ubsaude

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.rememberNavController
import br.edu.ifpe.ubsaude.ui.theme.UBSTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4

@RunWith(AndroidJUnit4::class)
class ProfileAuthInteractionTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun configuredGoogleButtonInvokesLoginCallback() {
        var clicks = 0
        showProfile(
            EstadoAutenticacao(configurada = true),
            onEntrar = { clicks++ }
        )

        composeRule.onNodeWithText("Entrar com Google").performClick()

        composeRule.runOnIdle { assertEquals(1, clicks) }
    }

    @Test
    fun unconfiguredGoogleLoginExplainsWhyNoButtonIsAvailable() {
        showProfile(EstadoAutenticacao(configurada = false))

        composeRule.onNodeWithText(
            "Login com Google indisponível: falta configurar o app no Firebase e incluir o google-services.json atualizado com o Client ID Web."
        ).assertIsDisplayed()
        assertTrue(
            composeRule.onAllNodesWithText("Entrar com Google")
                .fetchSemanticsNodes().isEmpty()
        )
    }

    @Test
    fun signingInShowsProgressIndicator() {
        showProfile(EstadoAutenticacao(configurada = true, processando = true))

        composeRule.onNodeWithText("Conectando...").assertIsDisplayed()
        composeRule.onNodeWithTag("google_sign_in_progress").assertIsDisplayed()
    }

    private fun showProfile(
        state: EstadoAutenticacao,
        onEntrar: () -> Unit = {}
    ) {
        composeRule.setContent {
            UBSTheme {
                ProfileScreen(
                    navController = rememberNavController(),
                    ultimoAgendamento = null,
                    estadoAutenticacao = state,
                    onEntrar = onEntrar,
                    onSair = {}
                )
            }
        }
    }
}
