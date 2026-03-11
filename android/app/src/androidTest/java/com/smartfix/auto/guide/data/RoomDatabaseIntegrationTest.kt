package com.smartfix.auto.guide.data

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.smartfix.auto.guide.data.local.db.ProcedureDao
import com.smartfix.auto.guide.data.local.db.SmartFixDatabase
import com.smartfix.auto.guide.data.local.mapper.EntityMapper
import com.smartfix.auto.guide.domain.model.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Integration test: Domain model → EntityMapper → Room DB → EntityMapper → Domain model.
 * Verifies round-trip persistence.
 */
@RunWith(AndroidJUnit4::class)
class RoomDatabaseIntegrationTest {

    private lateinit var database: SmartFixDatabase
    private lateinit var procedureDao: ProcedureDao

    private val testProcedure = RepairProcedure(
        id = "room-test-procedure",
        vehicleModel = "Toyota Corolla 2024",
        procedureType = ProcedureType.OIL_CHANGE,
        title = "エンジンオイル交換テスト",
        estimatedMinutes = 30,
        requiredTools = listOf("14mmソケットレンチ", "オイルフィルターレンチ"),
        steps = listOf(
            ProcedureStep(
                stepNumber = 1,
                stepType = StepType.DISASSEMBLY,
                instruction = "車両をジャッキアップする",
                cautions = listOf("ジャッキスタンドを必ず使用すること"),
                dangerLevel = DangerLevel.WARNING,
                overlayAnchors = listOf(
                    OverlayAnchor(
                        anchorId = "jack-point",
                        anchorType = AnchorType.HIGHLIGHT_CIRCLE,
                        relativePosition = Vector3(0.0f, -0.3f, 0.8f),
                        color = OverlayColor.ORANGE,
                        label = "ジャッキポイント"
                    )
                )
            ),
            ProcedureStep(
                stepNumber = 2,
                stepType = StepType.PART_REMOVAL,
                instruction = "ドレンボルトを外す",
                dangerLevel = DangerLevel.CAUTION,
                torqueSpec = TorqueSpec(
                    valueNm = 35.0f,
                    toleranceNm = 5.0f
                )
            )
        ),
        safetyRules = listOf(
            SafetyRule(
                ruleId = "hot-engine",
                severity = DangerLevel.DANGER,
                alertMessage = "高温注意！",
                appliesToSteps = listOf(1, 2)
            )
        )
    )

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(
            context,
            SmartFixDatabase::class.java
        ).allowMainThreadQueries().build()
        procedureDao = database.procedureDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndRetrieveProcedure() = runTest {
        // Domain → Entity
        val entity = EntityMapper.toProcedureEntity(testProcedure)
        val stepEntities = EntityMapper.toStepEntities(testProcedure.id, testProcedure.steps)

        // Insert
        procedureDao.insertProcedureWithSteps(entity, stepEntities)

        // Retrieve
        val retrievedEntity = procedureDao.getProcedureById("room-test-procedure")
        assertNotNull(retrievedEntity)

        val retrievedSteps = procedureDao.getStepsForProcedure("room-test-procedure")
        assertEquals(2, retrievedSteps.size)

        // Entity → Domain
        val retrievedProcedure = EntityMapper.toDomainProcedure(retrievedEntity!!, retrievedSteps)
        assertEquals(testProcedure.id, retrievedProcedure.id)
        assertEquals(testProcedure.vehicleModel, retrievedProcedure.vehicleModel)
        assertEquals(testProcedure.title, retrievedProcedure.title)
        assertEquals(testProcedure.procedureType, retrievedProcedure.procedureType)
        assertEquals(testProcedure.estimatedMinutes, retrievedProcedure.estimatedMinutes)
    }

    @Test
    fun roundTripPreservesStepDetails() = runTest {
        val entity = EntityMapper.toProcedureEntity(testProcedure)
        val stepEntities = EntityMapper.toStepEntities(testProcedure.id, testProcedure.steps)
        procedureDao.insertProcedureWithSteps(entity, stepEntities)

        val retrievedSteps = procedureDao.getStepsForProcedure("room-test-procedure")
        val step1 = EntityMapper.toDomainStep(retrievedSteps[0])
        val step2 = EntityMapper.toDomainStep(retrievedSteps[1])

        assertEquals("車両をジャッキアップする", step1.instruction)
        assertEquals(StepType.DISASSEMBLY, step1.stepType)
        assertEquals(DangerLevel.WARNING, step1.dangerLevel)
        assertEquals(1, step1.cautions.size)

        assertEquals("ドレンボルトを外す", step2.instruction)
        assertEquals(StepType.PART_REMOVAL, step2.stepType)
        assertNotNull(step2.torqueSpec)
        assertEquals(35.0f, step2.torqueSpec!!.valueNm, 0.01f)
    }

    @Test
    fun roundTripPreservesOverlayAnchors() = runTest {
        val entity = EntityMapper.toProcedureEntity(testProcedure)
        val stepEntities = EntityMapper.toStepEntities(testProcedure.id, testProcedure.steps)
        procedureDao.insertProcedureWithSteps(entity, stepEntities)

        val retrievedSteps = procedureDao.getStepsForProcedure("room-test-procedure")
        val step1 = EntityMapper.toDomainStep(retrievedSteps[0])

        assertEquals(1, step1.overlayAnchors.size)
        val anchor = step1.overlayAnchors[0]
        assertEquals("jack-point", anchor.anchorId)
        assertEquals(AnchorType.HIGHLIGHT_CIRCLE, anchor.anchorType)
        assertEquals(OverlayColor.ORANGE, anchor.color)
        assertEquals("ジャッキポイント", anchor.label)
    }

    @Test
    fun getAllProceduresFlowEmitsData() = runTest {
        val entity = EntityMapper.toProcedureEntity(testProcedure)
        val stepEntities = EntityMapper.toStepEntities(testProcedure.id, testProcedure.steps)
        procedureDao.insertProcedureWithSteps(entity, stepEntities)

        val procedures = procedureDao.getAllProcedures().first()
        assertEquals(1, procedures.size)
        assertEquals("room-test-procedure", procedures[0].id)
    }

    @Test
    fun deleteProcedureRemovesData() = runTest {
        val entity = EntityMapper.toProcedureEntity(testProcedure)
        val stepEntities = EntityMapper.toStepEntities(testProcedure.id, testProcedure.steps)
        procedureDao.insertProcedureWithSteps(entity, stepEntities)

        procedureDao.deleteProcedure("room-test-procedure")

        val retrieved = procedureDao.getProcedureById("room-test-procedure")
        assertNull(retrieved)
    }

    @Test
    fun procedureCountIsAccurate() = runTest {
        assertEquals(0, procedureDao.getProcedureCount())

        val entity = EntityMapper.toProcedureEntity(testProcedure)
        val stepEntities = EntityMapper.toStepEntities(testProcedure.id, testProcedure.steps)
        procedureDao.insertProcedureWithSteps(entity, stepEntities)

        assertEquals(1, procedureDao.getProcedureCount())
    }
}
