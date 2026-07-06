package com.qualitara.extproviderservice.models

import com.fasterxml.jackson.annotation.JsonInclude

@JsonInclude(JsonInclude.Include.NON_NULL)
data class ValidationResponse(
    val status: ValidationStatus,
    val items: List<Item>? = null,
    val warnings: List<String>? = null,
    val reason: String? = null,
)
