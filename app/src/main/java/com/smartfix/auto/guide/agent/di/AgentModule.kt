package com.smartfix.auto.guide.agent.di

import com.smartfix.auto.guide.agent.AgentOrchestrator
import com.smartfix.auto.guide.agent.AgentStateHolder
import com.smartfix.auto.guide.agent.GuideAgent
import com.smartfix.auto.guide.agent.NavigationAgent
import com.smartfix.auto.guide.agent.QaAgent
import com.smartfix.auto.guide.agent.SafetyAgent
import com.smartfix.auto.guide.domain.usecase.AdvanceStepUseCase
import com.smartfix.auto.guide.domain.usecase.CheckCompletionUseCase
import com.smartfix.auto.guide.domain.usecase.EvaluateSafetyUseCase
import com.smartfix.auto.guide.domain.usecase.GetOverlayDataUseCase
import com.smartfix.auto.guide.domain.usecase.LoadProcedureUseCase
import com.smartfix.auto.guide.domain.usecase.RetreatStepUseCase
import com.smartfix.auto.guide.domain.usecase.ReturnToDiagnosisUseCase
import com.smartfix.auto.guide.network.ConnectivityChecker
import com.smartfix.auto.guide.network.LlmApiClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AgentModule {

    @Provides
    @Singleton
    fun provideAgentCoroutineScope(): CoroutineScope {
        return CoroutineScope(SupervisorJob() + Dispatchers.Default)
    }

    @Provides
    @Singleton
    fun provideAgentStateHolder(): AgentStateHolder {
        return AgentStateHolder()
    }

    @Provides
    @Singleton
    fun provideSafetyAgent(
        evaluateSafetyUseCase: EvaluateSafetyUseCase,
        stateHolder: AgentStateHolder
    ): SafetyAgent {
        return SafetyAgent(evaluateSafetyUseCase, stateHolder)
    }

    @Provides
    @Singleton
    fun provideGuideAgent(
        advanceStepUseCase: AdvanceStepUseCase,
        retreatStepUseCase: RetreatStepUseCase,
        checkCompletionUseCase: CheckCompletionUseCase,
        getOverlayDataUseCase: GetOverlayDataUseCase,
        stateHolder: AgentStateHolder
    ): GuideAgent {
        return GuideAgent(
            advanceStepUseCase,
            retreatStepUseCase,
            checkCompletionUseCase,
            getOverlayDataUseCase,
            stateHolder
        )
    }

    @Provides
    @Singleton
    fun provideNavigationAgent(
        loadProcedureUseCase: LoadProcedureUseCase,
        returnToDiagnosisUseCase: ReturnToDiagnosisUseCase,
        stateHolder: AgentStateHolder
    ): NavigationAgent {
        return NavigationAgent(loadProcedureUseCase, returnToDiagnosisUseCase, stateHolder)
    }

    @Provides
    @Singleton
    fun provideQaAgent(
        llmApiClient: LlmApiClient,
        connectivityChecker: ConnectivityChecker,
        stateHolder: AgentStateHolder
    ): QaAgent {
        return QaAgent(llmApiClient, connectivityChecker, stateHolder)
    }

    @Provides
    @Singleton
    fun provideAgentOrchestrator(
        safetyAgent: SafetyAgent,
        guideAgent: GuideAgent,
        navigationAgent: NavigationAgent,
        qaAgent: QaAgent,
        scope: CoroutineScope
    ): AgentOrchestrator {
        return AgentOrchestrator(safetyAgent, guideAgent, navigationAgent, qaAgent, scope)
    }
}
