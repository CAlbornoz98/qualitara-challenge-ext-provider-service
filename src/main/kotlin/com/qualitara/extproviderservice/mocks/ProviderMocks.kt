package com.qualitara.extproviderservice.mocks

import com.qualitara.extproviderservice.models.Item
import com.qualitara.extproviderservice.models.ValidationRequest
import com.qualitara.extproviderservice.models.ValidationResponse
import com.qualitara.extproviderservice.models.ValidationStatus

/**
 * Hard-coded provider responses for the mock `/provider/validate` endpoint.
 *
 * Recognized combinations:
 * | accountId | apiKey            | Scenario    | HTTP |
 * |-----------|-------------------|-------------|------|
 * | 1001      | valid-key         | VALID       | 200  |
 * | 1002      | partial-key       | PARTIAL     | 200  |
 * | 1003      | unavailable-key   | UNAVAILABLE | 503  |
 * | *else*    | *else*            | INVALID     | 200  |
 */
object ProviderMocks {

    enum class Scenario { VALID, PARTIAL, UNAVAILABLE, INVALID }

    private val sampleItems = listOf(
        Item(1, "Widget", "A standard integrated widget"),
        Item(2, "Gadget", "A secondary gadget item"),
    )

    fun resolve(request: ValidationRequest): Scenario =
        when (request.accountId) {
            1001L if request.apiKey == "valid-key" -> Scenario.VALID
            1002L if request.apiKey == "partial-key" -> Scenario.PARTIAL
            1003L if request.apiKey == "unavailable-key" -> Scenario.UNAVAILABLE
            else -> Scenario.INVALID
        }

    fun valid(): ValidationResponse =
        ValidationResponse(
            status = ValidationStatus.VALID,
            items = sampleItems,
        )

    fun partial(): ValidationResponse =
        ValidationResponse(
            status = ValidationStatus.PARTIAL,
            items = sampleItems.take(1),
            warnings = listOf(
                "Item 2 failed to sync",
                "Rate limit approaching",
            ),
        )

    fun invalid(): ValidationResponse =
        ValidationResponse(
            status = ValidationStatus.INVALID,
            reason = "Invalid accountId/apiKey combination",
        )
}
