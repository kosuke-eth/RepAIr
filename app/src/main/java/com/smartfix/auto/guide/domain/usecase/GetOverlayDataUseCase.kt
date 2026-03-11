package com.smartfix.auto.guide.domain.usecase

import com.smartfix.auto.guide.domain.model.OverlayAnchor
import com.smartfix.auto.guide.domain.model.ProcedureStep
import javax.inject.Inject

class GetOverlayDataUseCase @Inject constructor() {

    operator fun invoke(step: ProcedureStep): List<OverlayAnchor> {
        return step.overlayAnchors
    }
}
