package br.edu.ifpe.ubsaude

import androidx.room.Room
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.sqlite.db.SupportSQLiteOpenHelper
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AgendamentoPersistenciaTest {
    @Test
    fun draftIsRestoredFromRoom() = runBlocking {
        val database = criarBanco()
        try {
            val rascunho = AgendamentoRascunho(
                nomePaciente = "Maria da Silva",
                cartaoSUS = "123456789012345",
                data = "04/11/2026",
                horario = "09:30",
                servico = "Odontologia",
                pacienteEhResponsavel = false
            )

            database.agendamentoDao().salvarRascunho(rascunho)

            assertEquals(rascunho, database.agendamentoDao().observarRascunho().first())
            assertEquals(emptyList<Agendamento>(), database.agendamentoDao().listar().first())
        } finally {
            database.close()
        }
    }

    @Test
    fun confirmingThirdPartyAppointmentPersistsOwnerAndClearsDraftAtomically() = runBlocking {
        val database = criarBanco()
        try {
            val dao = database.agendamentoDao()
            dao.salvarRascunho(
                AgendamentoRascunho(
                    nomePaciente = "Paciente",
                    cartaoSUS = "123456789012345",
                    data = "04/11/2026",
                    horario = "09:30",
                    servico = "Odontologia",
                    pacienteEhResponsavel = false
                )
            )
            val agendamento = Agendamento(
                nome = "Paciente",
                data = "04/11/2026",
                cartaoSUS = "123456789012345",
                horario = "09:30",
                servico = "Odontologia",
                responsavelUid = "uid-responsavel",
                responsavelNome = "Responsável",
                responsavelEmail = "responsavel@example.com",
                pacienteEhResponsavel = false
            )

            val id = dao.confirmar(agendamento)

            assertEquals(1L, id)
            assertNull(dao.observarRascunho().first())
            assertEquals(listOf(agendamento.copy(id = id.toInt())), dao.listar().first())
        } finally {
            database.close()
        }
    }

    @Test
    fun migrationPreservesAppointmentsCreatedBeforeResponsibleFieldsExisted() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val databaseName = "agendamento-migration-test.db"
        context.deleteDatabase(databaseName)
        val configuration = SupportSQLiteOpenHelper.Configuration.builder(context)
            .name(databaseName)
            .callback(object : SupportSQLiteOpenHelper.Callback(3) {
                override fun onCreate(database: SupportSQLiteDatabase) {
                    database.execSQL(
                        "CREATE TABLE `Cadastro` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "`nome` TEXT NOT NULL, `cartaoSUS` TEXT NOT NULL, " +
                            "`dataNascimento` TEXT NOT NULL, `telefone` TEXT NOT NULL)"
                    )
                    database.execSQL(
                        "CREATE TABLE `Agendamento` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "`nome` TEXT NOT NULL, `data` TEXT NOT NULL, `cartaoSUS` TEXT NOT NULL, " +
                            "`horario` TEXT NOT NULL, `servico` TEXT NOT NULL)"
                    )
                    database.execSQL(
                        "CREATE TABLE `Servico` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "`nome` TEXT NOT NULL, `descricao` TEXT NOT NULL, `horario` TEXT NOT NULL)"
                    )
                    database.execSQL(
                        "INSERT INTO `Agendamento` (`id`, `nome`, `data`, `cartaoSUS`, `horario`, `servico`) " +
                            "VALUES (7, 'Ana', '04/11/2026', '123456789012345', '09:30', 'Odontologia')"
                    )
                }

                override fun onUpgrade(
                    database: SupportSQLiteDatabase,
                    oldVersion: Int,
                    newVersion: Int
                ) = Unit
            })
            .build()
        val legacyHelper = FrameworkSQLiteOpenHelperFactory().create(configuration)
        legacyHelper.writableDatabase
        legacyHelper.close()

        val upgradedDatabase = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            databaseName
        ).addMigrations(AppDatabase.MIGRATION_3_4).build()
        try {
            val preserved = upgradedDatabase.agendamentoDao().listar().first().single()

            assertEquals(7, preserved.id)
            assertEquals("Ana", preserved.nome)
            assertNull(preserved.responsavelUid)
            assertTrue(preserved.pacienteEhResponsavel)
        } finally {
            upgradedDatabase.close()
            context.deleteDatabase(databaseName)
        }
    }

    private fun criarBanco(): AppDatabase = Room.inMemoryDatabaseBuilder(
        InstrumentationRegistry.getInstrumentation().targetContext,
        AppDatabase::class.java
    ).allowMainThreadQueries().build()
}
