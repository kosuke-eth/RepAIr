package com.smartfix.auto.guide.data

import com.smartfix.auto.guide.domain.model.DangerLevel
import com.smartfix.auto.guide.domain.model.ProcedureType
import com.smartfix.auto.guide.domain.model.RepairProcedure
import com.smartfix.auto.guide.domain.model.StepType
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProcedureJsonParserTest {

    private val json = Json { ignoreUnknownKeys = true; isLenient = true }

    private val sampleJson = """
    {
      "id": "oil-change-2024-corolla",
      "vehicleModel": "Toyota Corolla 2024",
      "procedureType": "OIL_CHANGE",
      "title": "エンジンオイル交換",
      "estimatedMinutes": 30,
      "requiredTools": ["14mmソケットレンチ", "オイルフィルターレンチ"],
      "safetyRules": [{
        "ruleId": "hot-engine",
        "severity": "DANGER",
        "alertMessage": "高温注意！",
        "appliesToSteps": [1, 2, 3],
        "isProhibition": false
      }],
      "steps": [{
        "stepNumber": 1,
        "stepType": "DISASSEMBLY",
        "instruction": "車両をジャッキアップする",
        "cautions": ["ジャッキスタンドを使用すること"],
        "dangerLevel": "WARNING",
        "overlayAnchors": [{
          "anchorId": "jack-point",
          "anchorType": "HIGHLIGHT_CIRCLE",
          "relativePosition": {"x": 0.0, "y": -0.3, "z": 0.8},
          "color": "ORANGE",
          "label": "ジャッキポイント",
          "animationType": "PULSE"
        }],
        "mediaAssets": []
      }]
    }
    """.trimIndent()

    @Test
    fun `parses procedure from JSON string`() {
        val procedure = json.decodeFromString<RepairProcedure>(sampleJson)
        assertEquals("oil-change-2024-corolla", procedure.id)
        assertEquals("Toyota Corolla 2024", procedure.vehicleModel)
        assertEquals(ProcedureType.OIL_CHANGE, procedure.procedureType)
        assertEquals("エンジンオイル交換", procedure.title)
        assertEquals(30, procedure.estimatedMinutes)
    }

    @Test
    fun `parses required tools`() {
        val procedure = json.decodeFromString<RepairProcedure>(sampleJson)
        assertEquals(2, procedure.requiredTools.size)
        assertTrue(procedure.requiredTools.contains("14mmソケットレンチ"))
    }

    @Test
    fun `parses safety rules`() {
        val procedure = json.decodeFromString<RepairProcedure>(sampleJson)
        assertEquals(1, procedure.safetyRules.size)
        val rule = procedure.safetyRules[0]
        assertEquals("hot-engine", rule.ruleId)
        assertEquals(DangerLevel.DANGER, rule.severity)
        assertEquals(listOf(1, 2, 3), rule.appliesToSteps)
    }

    @Test
    fun `parses steps`() {
        val procedure = json.decodeFromString<RepairProcedure>(sampleJson)
        assertEquals(1, procedure.steps.size)
        val step = procedure.steps[0]
        assertEquals(1, step.stepNumber)
        assertEquals(StepType.DISASSEMBLY, step.stepType)
        assertEquals(DangerLevel.WARNING, step.dangerLevel)
    }

    @Test
    fun `parses overlay anchors in steps`() {
        val procedure = json.decodeFromString<RepairProcedure>(sampleJson)
        val step = procedure.steps[0]
        assertEquals(1, step.overlayAnchors.size)
        val anchor = step.overlayAnchors[0]
        assertEquals("jack-point", anchor.anchorId)
        assertNotNull(anchor.relativePosition)
    }

    @Test
    fun `parses cautions in steps`() {
        val procedure = json.decodeFromString<RepairProcedure>(sampleJson)
        val step = procedure.steps[0]
        assertEquals(1, step.cautions.size)
        assertTrue(step.cautions[0].contains("ジャッキスタンド"))
    }
}
