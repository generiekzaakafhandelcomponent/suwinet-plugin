package com.ritense.valtimoplugins.suwinet.service

import com.ritense.valtimoplugins.suwinet.model.brp.NationaliteitDto
import org.springframework.core.io.ClassPathResource
import tools.jackson.module.kotlin.jacksonObjectMapper
import tools.jackson.module.kotlin.readValue

class NationaliteitenService {
    private var nationaliteiten: List<NationaliteitDto>

    init {
        val nationaliteitenTable = ClassPathResource(BRONDATA_NATIONALITEITEN_TABLE_JSON)
        this.nationaliteiten = objectMapper.readValue(nationaliteitenTable.inputStream)
    }

    fun getNationaliteit(code: String?): NationaliteitDto? = nationaliteiten.firstOrNull { it.code == code }

    companion object {
        private val BRONDATA_NATIONALITEITEN_TABLE_JSON = "brondata/nationaliteiten_table.json"
        private val objectMapper = jacksonObjectMapper()
    }
}
