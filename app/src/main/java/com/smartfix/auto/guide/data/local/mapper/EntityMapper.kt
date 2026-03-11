package com.smartfix.auto.guide.data.local.mapper

import com.smartfix.auto.guide.data.local.entity.ProcedureEntity
import com.smartfix.auto.guide.data.local.entity.StepEntity
import com.smartfix.auto.guide.data.local.entity.PartEntity
import com.smartfix.auto.guide.data.local.entity.SafetyRuleEntity
import com.smartfix.auto.guide.domain.model.*
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object EntityMapper {

    private val json = Json { ignoreUnknownKeys = true }

    fun toProcedureEntity(procedure: RepairProcedure): ProcedureEntity {
        return ProcedureEntity(
            id = procedure.id,
            vehicleModel = procedure.vehicleModel,
            procedureType = procedure.procedureType.name,
            title = procedure.title,
            estimatedMinutes = procedure.estimatedMinutes,
            requiredToolsJson = json.encodeToString(procedure.requiredTools),
            safetyRulesJson = json.encodeToString(procedure.safetyRules)
        )
    }

    fun toStepEntities(procedureId: String, steps: List<ProcedureStep>): List<StepEntity> {
        return steps.map { step ->
            StepEntity(
                procedureId = procedureId,
                stepNumber = step.stepNumber,
                stepType = step.stepType.name,
                instruction = step.instruction,
                detailedInstruction = step.detailedInstruction,
                cautionsJson = json.encodeToString(step.cautions),
                torqueSpecJson = step.torqueSpec?.let { json.encodeToString(it) },
                overlayAnchorsJson = json.encodeToString(step.overlayAnchors),
                mediaAssetsJson = json.encodeToString(step.mediaAssets),
                completionCheckJson = step.completionCheck?.let { json.encodeToString(it) },
                dangerLevel = step.dangerLevel.name,
                partRemovalOrder = step.partRemovalOrder
            )
        }
    }

    fun toDomainProcedure(
        entity: ProcedureEntity,
        stepEntities: List<StepEntity>
    ): RepairProcedure {
        return RepairProcedure(
            id = entity.id,
            vehicleModel = entity.vehicleModel,
            procedureType = ProcedureType.valueOf(entity.procedureType),
            title = entity.title,
            estimatedMinutes = entity.estimatedMinutes,
            steps = stepEntities.map { toDomainStep(it) },
            requiredTools = json.decodeFromString(entity.requiredToolsJson),
            safetyRules = json.decodeFromString(entity.safetyRulesJson)
        )
    }

    fun toDomainStep(entity: StepEntity): ProcedureStep {
        return ProcedureStep(
            stepNumber = entity.stepNumber,
            stepType = StepType.valueOf(entity.stepType),
            instruction = entity.instruction,
            detailedInstruction = entity.detailedInstruction,
            cautions = json.decodeFromString(entity.cautionsJson),
            torqueSpec = entity.torqueSpecJson?.let { json.decodeFromString(it) },
            overlayAnchors = json.decodeFromString(entity.overlayAnchorsJson),
            mediaAssets = json.decodeFromString(entity.mediaAssetsJson),
            completionCheck = entity.completionCheckJson?.let { json.decodeFromString(it) },
            dangerLevel = DangerLevel.valueOf(entity.dangerLevel),
            partRemovalOrder = entity.partRemovalOrder
        )
    }

    fun toDomainPart(entity: PartEntity): Part {
        return Part(
            partId = entity.partId,
            name = entity.name,
            partNumber = entity.partNumber,
            description = entity.description,
            location = entity.location
        )
    }

    fun toPartEntity(part: Part): PartEntity {
        return PartEntity(
            partId = part.partId,
            name = part.name,
            partNumber = part.partNumber,
            description = part.description,
            location = part.location
        )
    }

    fun toDomainSafetyRule(entity: SafetyRuleEntity): SafetyRule {
        return SafetyRule(
            ruleId = entity.ruleId,
            severity = DangerLevel.valueOf(entity.severity),
            condition = entity.condition,
            alertMessage = entity.alertMessage,
            appliesToSteps = json.decodeFromString(entity.appliesToStepsJson),
            isProhibition = entity.isProhibition
        )
    }

    fun toSafetyRuleEntity(rule: SafetyRule): SafetyRuleEntity {
        return SafetyRuleEntity(
            ruleId = rule.ruleId,
            severity = rule.severity.name,
            condition = rule.condition,
            alertMessage = rule.alertMessage,
            appliesToStepsJson = json.encodeToString(rule.appliesToSteps),
            isProhibition = rule.isProhibition
        )
    }
}
