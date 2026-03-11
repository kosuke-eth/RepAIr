package com.smartfix.auto.guide.voice

import com.smartfix.auto.guide.agent.AgentMessage
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VoiceCommandParser @Inject constructor(
    private val intentClassifier: IntentClassifier
) {

    fun parse(recognizedText: String): AgentMessage {
        return when (val result = intentClassifier.classify(recognizedText)) {
            is ClassificationResult.FixedCommand -> {
                AgentMessage.VoiceCommandReceived(result.command)
            }
            is ClassificationResult.FreeQuestion -> {
                AgentMessage.FreeQuestionReceived(result.question)
            }
        }
    }
}
