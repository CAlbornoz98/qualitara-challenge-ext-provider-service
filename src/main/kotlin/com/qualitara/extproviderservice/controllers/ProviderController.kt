package com.qualitara.extproviderservice.controllers

import com.qualitara.extproviderservice.mocks.ProviderMocks
import com.qualitara.extproviderservice.mocks.ProviderMocks.Scenario
import com.qualitara.extproviderservice.models.ValidationRequest
import com.qualitara.extproviderservice.models.ValidationResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/provider")
class ProviderController {

    @PostMapping("/validate")
    fun validate(@RequestBody request: ValidationRequest): ResponseEntity<ValidationResponse> =
        when (ProviderMocks.resolve(request)) {
            Scenario.VALID -> ResponseEntity.ok(ProviderMocks.valid())
            Scenario.PARTIAL -> ResponseEntity.ok(ProviderMocks.partial())
            Scenario.UNAVAILABLE -> ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build()
            Scenario.INVALID -> ResponseEntity.ok(ProviderMocks.invalid())
        }
}
