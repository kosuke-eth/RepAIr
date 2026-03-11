package com.smartfix.auto.guide.voice

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JapaneseCommandMapper @Inject constructor() {

    private data class CommandMapping(
        val exactMatches: List<String>,
        val partialMatches: List<String>,
        val command: VoiceCommand
    )

    private val mappings = listOf(
        CommandMapping(
            exactMatches = listOf("次へ", "次", "つぎ", "次のステップ", "次に進む"),
            partialMatches = listOf("次へ", "つぎ", "次のステップ", "次に進"),
            command = VoiceCommand.Next
        ),
        CommandMapping(
            exactMatches = listOf("戻る", "もどる", "前", "前に戻る", "戻って"),
            partialMatches = listOf("前に戻", "戻る", "もどる"),
            command = VoiceCommand.Back
        ),
        CommandMapping(
            exactMatches = listOf("拡大", "ズーム", "大きく"),
            partialMatches = listOf("拡大", "ズーム", "大きく"),
            command = VoiceCommand.Zoom
        ),
        CommandMapping(
            exactMatches = listOf("縮小", "小さく"),
            partialMatches = listOf("縮小", "小さく"),
            command = VoiceCommand.ZoomOut
        ),
        CommandMapping(
            exactMatches = listOf("図解を表示", "図を見せて", "ダイアグラム"),
            partialMatches = listOf("図解", "図を見せ", "ダイアグラム"),
            command = VoiceCommand.ShowDiagram
        ),
        CommandMapping(
            exactMatches = listOf("動画を見せて", "ビデオ"),
            partialMatches = listOf("動画", "ビデオ"),
            command = VoiceCommand.ShowVideo
        ),
        CommandMapping(
            exactMatches = listOf("もう一度", "もう一回", "リピート", "繰り返して", "繰り返し"),
            partialMatches = listOf("もう一度", "もう一回", "リピート", "繰り返"),
            command = VoiceCommand.RepeatInstruction
        ),
        CommandMapping(
            exactMatches = listOf("詳細", "詳しく"),
            partialMatches = listOf("詳細", "詳しく"),
            command = VoiceCommand.ShowDetail
        ),
        CommandMapping(
            exactMatches = listOf("確認", "OK", "完了"),
            partialMatches = listOf("確認", "OK", "ok", "完了"),
            command = VoiceCommand.Confirm
        ),
        CommandMapping(
            exactMatches = listOf("診断に戻る"),
            partialMatches = listOf("診断に戻"),
            command = VoiceCommand.ReturnToDiagnosis
        ),
        CommandMapping(
            exactMatches = listOf("ヘルプ", "助けて", "コマンド一覧"),
            partialMatches = listOf("ヘルプ", "助けて", "コマンド一覧"),
            command = VoiceCommand.Help
        )
    )

    fun map(input: String): VoiceCommand {
        val normalized = input.trim()

        // Exact match
        for (mapping in mappings) {
            if (mapping.exactMatches.any { it.equals(normalized, ignoreCase = true) }) {
                return mapping.command
            }
        }

        // Partial match (contains)
        for (mapping in mappings) {
            if (mapping.partialMatches.any { normalized.contains(it, ignoreCase = true) }) {
                return mapping.command
            }
        }

        return VoiceCommand.Unknown(normalized)
    }
}
