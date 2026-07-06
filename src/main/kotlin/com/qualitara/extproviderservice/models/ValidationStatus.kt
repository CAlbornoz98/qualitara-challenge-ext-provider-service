package com.qualitara.extproviderservice.models

import com.fasterxml.jackson.annotation.JsonValue

enum class ValidationStatus(@get:JsonValue val value: String) {
    VALID("valid"),
    PARTIAL("partial"),
    INVALID("invalid"),
}
