package com.smartfix.auto.guide.voice

import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class IntentClassifierTest {

    private lateinit var classifier: IntentClassifier

    @Before
    fun setup() {
        classifier = IntentClassifier(JapaneseCommandMapper())
    }

    @Test
    fun `next command is classified as fixed command`() {
        val result = classifier.classify("次へ")
        assertTrue(result is ClassificationResult.FixedCommand)
        val command = (result as ClassificationResult.FixedCommand).command
        assertTrue(command is VoiceCommand.Next)
    }

    @Test
    fun `back command is classified as fixed command`() {
        val result = classifier.classify("戻る")
        assertTrue(result is ClassificationResult.FixedCommand)
        val command = (result as ClassificationResult.FixedCommand).command
        assertTrue(command is VoiceCommand.Back)
    }

    @Test
    fun `zoom command is classified as fixed command`() {
        val result = classifier.classify("拡大")
        assertTrue(result is ClassificationResult.FixedCommand)
        val command = (result as ClassificationResult.FixedCommand).command
        assertTrue(command is VoiceCommand.Zoom)
    }

    @Test
    fun `confirm command is classified as fixed command`() {
        val result = classifier.classify("確認")
        assertTrue(result is ClassificationResult.FixedCommand)
        val command = (result as ClassificationResult.FixedCommand).command
        assertTrue(command is VoiceCommand.Confirm)
    }

    @Test
    fun `help command is classified as fixed command`() {
        val result = classifier.classify("ヘルプ")
        assertTrue(result is ClassificationResult.FixedCommand)
        val command = (result as ClassificationResult.FixedCommand).command
        assertTrue(command is VoiceCommand.Help)
    }

    @Test
    fun `return to diagnosis is classified as fixed command`() {
        val result = classifier.classify("診断に戻る")
        assertTrue(result is ClassificationResult.FixedCommand)
        val command = (result as ClassificationResult.FixedCommand).command
        assertTrue(command is VoiceCommand.ReturnToDiagnosis)
    }

    @Test
    fun `question with naze is classified as free question`() {
        val result = classifier.classify("なぜこのボルトを外す必要がありますか")
        assertTrue(result is ClassificationResult.FreeQuestion)
    }

    @Test
    fun `question with nani is classified as free question`() {
        val result = classifier.classify("何ミリのソケットが必要ですか")
        assertTrue(result is ClassificationResult.FreeQuestion)
    }

    @Test
    fun `question with question mark is classified as free question`() {
        val result = classifier.classify("このボルトのサイズは？")
        assertTrue(result is ClassificationResult.FreeQuestion)
    }

    @Test
    fun `unknown text is classified as free question`() {
        val result = classifier.classify("トルクレンチの使い方を教えて")
        assertTrue(result is ClassificationResult.FreeQuestion)
    }

    @Test
    fun `empty string is classified as free question`() {
        val result = classifier.classify("")
        assertTrue(result is ClassificationResult.FreeQuestion)
    }
}
