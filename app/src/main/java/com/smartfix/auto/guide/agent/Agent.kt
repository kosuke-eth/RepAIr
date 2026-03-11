package com.smartfix.auto.guide.agent

interface Agent {
    suspend fun handleMessage(message: AgentMessage): AgentMessage?
}
