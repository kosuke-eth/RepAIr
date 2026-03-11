package com.smartfix.auto.guide.voice

import com.smartfix.auto.guide.agent.AgentMessage
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Integration test: Japanese voice text → IntentClassifier → VoiceCommandParser → AgentMessage.
 */
class VoiceToAgentIntegrationTest {

    private lateinit var parser: VoiceCommandParser
    private lateinit var classifier: IntentClassifier

    @Before
    fun setup() {
        val mapper = JapaneseCommandMapper()
        classifier = IntentClassifier(mapper)
        parser = VoiceCommandParser(classifier)
    }

    // --- Fixed command recognition ---

    @Test
    fun nextCommandVariants() {
        val variants = listOf("次へ", "次のステップ", "次に進む", "次")
        for (text in variants) {
            val result = parser.parse(text)
            assertTrue(
                "'$text' should produce VoiceCommandReceived, got $result",
                result is AgentMessage.VoiceCommandReceived
            )
            val cmd = (result as AgentMessage.VoiceCommandReceived).command
            assertTrue(
                "'$text' should map to Next, got $cmd",
                cmd is VoiceCommand.Next
            )
        }
    }

    @Test
    fun backCommandVariants() {
        val variants = listOf("戻る", "前に戻る", "もどる")
        for (text in variants) {
            val result = parser.parse(text)
            assertTrue(result is AgentMessage.VoiceCommandReceived)
            val cmd = (result as AgentMessage.VoiceCommandReceived).command
            assertTrue("'$text' should map to Back, got $cmd", cmd is VoiceCommand.Back)
        }
    }

    @Test
    fun repeatCommandVariants() {
        val variants = listOf("もう一度", "繰り返し", "もう一回")
        for (text in variants) {
            val result = parser.parse(text)
            assertTrue(result is AgentMessage.VoiceCommandReceived)
            val cmd = (result as AgentMessage.VoiceCommandReceived).command
            assertTrue(
                "'$text' should map to RepeatInstruction, got $cmd",
                cmd is VoiceCommand.RepeatInstruction
            )
        }
    }

    @Test
    fun confirmCommand() {
        val result = parser.parse("確認")
        assertTrue(result is AgentMessage.VoiceCommandReceived)
        val cmd = (result as AgentMessage.VoiceCommandReceived).command
        assertTrue(cmd is VoiceCommand.Confirm)
    }

    @Test
    fun zoomCommand() {
        val result = parser.parse("拡大")
        assertTrue(result is AgentMessage.VoiceCommandReceived)
        val cmd = (result as AgentMessage.VoiceCommandReceived).command
        assertTrue(cmd is VoiceCommand.Zoom)
    }

    @Test
    fun diagramCommand() {
        val result = parser.parse("図解を表示")
        assertTrue(result is AgentMessage.VoiceCommandReceived)
        val cmd = (result as AgentMessage.VoiceCommandReceived).command
        assertTrue(cmd is VoiceCommand.ShowDiagram)
    }

    @Test
    fun returnToDiagnosisCommand() {
        val result = parser.parse("診断に戻る")
        assertTrue(result is AgentMessage.VoiceCommandReceived)
        val cmd = (result as AgentMessage.VoiceCommandReceived).command
        assertTrue(cmd is VoiceCommand.ReturnToDiagnosis)
    }

    @Test
    fun helpCommand() {
        val result = parser.parse("ヘルプ")
        assertTrue(result is AgentMessage.VoiceCommandReceived)
        val cmd = (result as AgentMessage.VoiceCommandReceived).command
        assertTrue(cmd is VoiceCommand.Help)
    }

    // --- Free question detection ---

    @Test
    fun freeQuestionWithQuestionWord() {
        val questions = listOf(
            "このボルトのサイズは何ですか",
            "なぜこの手順が必要ですか",
            "どのレンチを使えばいいですか",
            "トルク値はどれくらいですか"
        )
        for (text in questions) {
            val result = parser.parse(text)
            assertTrue(
                "'$text' should be FreeQuestionReceived, got $result",
                result is AgentMessage.FreeQuestionReceived
            )
        }
    }

    @Test
    fun freeQuestionLongUnknownText() {
        val result = parser.parse("オイルフィルターの交換頻度について教えてください")
        assertTrue(result is AgentMessage.FreeQuestionReceived)
    }

    // --- Edge cases ---

    @Test
    fun emptyInputHandled() {
        val result = parser.parse("")
        // Should either be a VoiceCommandReceived(Unknown) or FreeQuestion
        assertNotNull(result)
    }

    @Test
    fun singleCharacterInput() {
        val result = parser.parse("あ")
        assertNotNull(result)
    }

    @Test
    fun commandWithExtraWhitespace() {
        val result = parser.parse("  次へ  ")
        assertTrue(result is AgentMessage.VoiceCommandReceived)
    }
}
