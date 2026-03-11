package com.smartfix.auto.guide.voice

import javax.inject.Inject
import javax.inject.Singleton

sealed class ClassificationResult {
    data class FixedCommand(val command: VoiceCommand) : ClassificationResult()
    data class FreeQuestion(val question: String) : ClassificationResult()
}

@Singleton
class IntentClassifier @Inject constructor(
    private val commandMapper: JapaneseCommandMapper
) {

    companion object {
        private val QUESTION_MARKERS = listOf(
            "なぜ", "どうして", "何", "どの", "いつ", "どこ", "どうやって",
            "なに", "どれ", "どう", "いくつ", "いくら", "だれ", "誰"
        )
        private const val QUESTION_MARK = "？"
        private const val QUESTION_MARK_ASCII = "?"
    }

    fun classify(input: String): ClassificationResult {
        val trimmed = input.trim()
        if (trimmed.isEmpty()) {
            return ClassificationResult.FreeQuestion(trimmed)
        }

        val command = commandMapper.map(trimmed)

        return if (command !is VoiceCommand.Unknown) {
            ClassificationResult.FixedCommand(command)
        } else {
            // All non-fixed-command inputs are treated as free questions
            ClassificationResult.FreeQuestion(trimmed)
        }
    }

    fun isQuestion(input: String): Boolean {
        val trimmed = input.trim()
        if (trimmed.contains(QUESTION_MARK) || trimmed.contains(QUESTION_MARK_ASCII)) {
            return true
        }
        return QUESTION_MARKERS.any { trimmed.contains(it) }
    }
}
