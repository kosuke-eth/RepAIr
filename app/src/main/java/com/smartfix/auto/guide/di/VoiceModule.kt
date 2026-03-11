package com.smartfix.auto.guide.di

import android.content.Context
import com.smartfix.auto.guide.voice.IntentClassifier
import com.smartfix.auto.guide.voice.JapaneseCommandMapper
import com.smartfix.auto.guide.voice.VoiceCommandParser
import com.smartfix.auto.guide.voice.VoiceCommandRecognizer
import com.smartfix.auto.guide.voice.VoiceFeedbackSpeaker
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object VoiceModule {

    @Provides
    @Singleton
    fun provideJapaneseCommandMapper(): JapaneseCommandMapper {
        return JapaneseCommandMapper()
    }

    @Provides
    @Singleton
    fun provideIntentClassifier(
        commandMapper: JapaneseCommandMapper
    ): IntentClassifier {
        return IntentClassifier(commandMapper)
    }

    @Provides
    @Singleton
    fun provideVoiceCommandParser(
        intentClassifier: IntentClassifier
    ): VoiceCommandParser {
        return VoiceCommandParser(intentClassifier)
    }

    @Provides
    @Singleton
    fun provideVoiceCommandRecognizer(
        @ApplicationContext context: Context
    ): VoiceCommandRecognizer {
        return VoiceCommandRecognizer(context)
    }

    @Provides
    @Singleton
    fun provideVoiceFeedbackSpeaker(
        @ApplicationContext context: Context
    ): VoiceFeedbackSpeaker {
        return VoiceFeedbackSpeaker(context)
    }
}
