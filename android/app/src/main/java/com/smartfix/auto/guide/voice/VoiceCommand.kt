package com.smartfix.auto.guide.voice

sealed class VoiceCommand {
    data object Next : VoiceCommand()
    data object Back : VoiceCommand()
    data object Zoom : VoiceCommand()
    data object ZoomOut : VoiceCommand()
    data object ShowDiagram : VoiceCommand()
    data object ShowVideo : VoiceCommand()
    data object RepeatInstruction : VoiceCommand()
    data object ShowDetail : VoiceCommand()
    data object Confirm : VoiceCommand()
    data object ReturnToDiagnosis : VoiceCommand()
    data object Help : VoiceCommand()
    data class Unknown(val raw: String) : VoiceCommand()
}
