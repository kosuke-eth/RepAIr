package com.smartfix.auto.guide.voice

import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class JapaneseCommandMapperTest {

    private lateinit var mapper: JapaneseCommandMapper

    @Before
    fun setup() {
        mapper = JapaneseCommandMapper()
    }

    @Test
    fun `maps tsugi he to Next`() {
        assertTrue(mapper.map("次へ") is VoiceCommand.Next)
    }

    @Test
    fun `maps tsugi to Next`() {
        assertTrue(mapper.map("次") is VoiceCommand.Next)
    }

    @Test
    fun `maps modoru to Back`() {
        assertTrue(mapper.map("戻る") is VoiceCommand.Back)
    }

    @Test
    fun `maps kakudai to Zoom`() {
        assertTrue(mapper.map("拡大") is VoiceCommand.Zoom)
    }

    @Test
    fun `maps shukushou to ZoomOut`() {
        assertTrue(mapper.map("縮小") is VoiceCommand.ZoomOut)
    }

    @Test
    fun `maps zukai wo hyouji to ShowDiagram`() {
        assertTrue(mapper.map("図解を表示") is VoiceCommand.ShowDiagram)
    }

    @Test
    fun `maps mouichido to RepeatInstruction`() {
        assertTrue(mapper.map("もう一度") is VoiceCommand.RepeatInstruction)
    }

    @Test
    fun `maps kakunin to Confirm`() {
        assertTrue(mapper.map("確認") is VoiceCommand.Confirm)
    }

    @Test
    fun `maps OK to Confirm`() {
        assertTrue(mapper.map("OK") is VoiceCommand.Confirm)
    }

    @Test
    fun `maps shindan ni modoru to ReturnToDiagnosis`() {
        assertTrue(mapper.map("診断に戻る") is VoiceCommand.ReturnToDiagnosis)
    }

    @Test
    fun `maps help to Help`() {
        assertTrue(mapper.map("ヘルプ") is VoiceCommand.Help)
    }

    @Test
    fun `maps tasukete to Help`() {
        assertTrue(mapper.map("助けて") is VoiceCommand.Help)
    }

    @Test
    fun `maps unknown text to Unknown`() {
        val result = mapper.map("なぜこのボルトを外すのですか")
        assertTrue(result is VoiceCommand.Unknown)
    }

    @Test
    fun `partial match works for zukai`() {
        assertTrue(mapper.map("図を見せて") is VoiceCommand.ShowDiagram)
    }

    @Test
    fun `partial match works for shousai`() {
        assertTrue(mapper.map("詳しく教えて") is VoiceCommand.ShowDetail)
    }
}
