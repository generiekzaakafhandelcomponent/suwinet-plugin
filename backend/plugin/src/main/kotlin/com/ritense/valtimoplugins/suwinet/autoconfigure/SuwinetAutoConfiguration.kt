package com.ritense.valtimoplugins.suwinet.autoconfigure

import com.ritense.document.service.DocumentService
import com.ritense.plugin.service.PluginService
import com.ritense.valtimo.contract.annotation.ProcessBean
import com.ritense.valtimoplugins.suwinet.client.SuwinetSOAPClient
import com.ritense.valtimoplugins.suwinet.dynamic.DynamicResponseFactory
import com.ritense.valtimoplugins.suwinet.plugin.SuwiNetPluginFactory
import com.ritense.valtimoplugins.suwinet.service.DateTimeService
import com.ritense.valtimoplugins.suwinet.service.SuwinetBijstandsregelingenService
import com.ritense.valtimoplugins.suwinet.service.SuwinetBrpInfoService
import com.ritense.valtimoplugins.suwinet.service.SuwinetBrpStoreToDocService
import com.ritense.valtimoplugins.suwinet.service.SuwinetDocumentWriterService
import com.ritense.valtimoplugins.suwinet.service.SuwinetDuoPersoonsInfoService
import com.ritense.valtimoplugins.suwinet.service.SuwinetDuoStudiefinancieringInfoService
import com.ritense.valtimoplugins.suwinet.service.SuwinetKadasterInfoService
import com.ritense.valtimoplugins.suwinet.service.SuwinetRdwService
import com.ritense.valtimoplugins.suwinet.service.SuwinetSvbPersoonsInfoService
import com.ritense.valtimoplugins.suwinet.service.SuwinetUwvPersoonsIkvService
import com.ritense.valtimoplugins.suwinet.service.SuwinetUwvWerknemersverzekeringenService
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import tools.jackson.databind.ObjectMapper

@Configuration
class SuwinetAutoConfiguration {
    @Bean
    @ProcessBean
    fun suwinetDocumentWriterService(documentService: DocumentService): SuwinetDocumentWriterService =
        SuwinetDocumentWriterService(documentService)

    @Bean
    fun suwinetSOAPClient(): SuwinetSOAPClient = SuwinetSOAPClient()

    @Bean
    fun dynamicResponseFactory(objectMapper: ObjectMapper): DynamicResponseFactory =
        DynamicResponseFactory(objectMapper)

    @Bean
    @ProcessBean
    fun dateTimeService(): DateTimeService = DateTimeService()

    @Bean
    @ProcessBean
    fun suwinetBrpInfoService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetBrpInfoService = SuwinetBrpInfoService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetRdwService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetRdwService = SuwinetRdwService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetDUOPersoonsInfoService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetDuoPersoonsInfoService = SuwinetDuoPersoonsInfoService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetDuoStudiefinancieringInfoService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetDuoStudiefinancieringInfoService =
        SuwinetDuoStudiefinancieringInfoService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetSvbPersoonsInfoService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetSvbPersoonsInfoService = SuwinetSvbPersoonsInfoService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetUwvPersoonsIkvService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetUwvPersoonsIkvService = SuwinetUwvPersoonsIkvService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetKadasterInfoService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetKadasterInfoService = SuwinetKadasterInfoService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetBrpStoreToDocService(
        suwinetDocumentWriterService: SuwinetDocumentWriterService,
        documentService: DocumentService,
        @Value("\${implementation.suwinet.maxAgeKindAlsThuiswonend:99}") maxAgeKindAlsThuiswonend: Int,
    ): SuwinetBrpStoreToDocService =
        SuwinetBrpStoreToDocService(
            suwinetDocumentWriterService,
            documentService,
            DateTimeService(),
            maxAgeKindAlsThuiswonend,
        )

    @Bean
    @ProcessBean
    fun suwinetBijstandsRegelingenInfoService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetBijstandsregelingenService = SuwinetBijstandsregelingenService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    @ProcessBean
    fun suwinetUwvWerknemersverzekeringenService(
        suwinetSOAPClient: SuwinetSOAPClient,
        dynamicResponseFactory: DynamicResponseFactory,
    ): SuwinetUwvWerknemersverzekeringenService =
        SuwinetUwvWerknemersverzekeringenService(suwinetSOAPClient, dynamicResponseFactory)

    @Bean
    fun suwiNetPluginFactory(
        pluginService: PluginService,
        suwinetBrpInfoService: SuwinetBrpInfoService,
        suwinetRdwService: SuwinetRdwService,
        suwinetDuoPersoonsInfoService: SuwinetDuoPersoonsInfoService,
        suwinetDuoStudiefinancieringInfoService: SuwinetDuoStudiefinancieringInfoService,
        suwinetSvbPersoonsInfoService: SuwinetSvbPersoonsInfoService,
        suwinetUwvPersoonsIkvService: SuwinetUwvPersoonsIkvService,
        suwinetKadasterInfoService: SuwinetKadasterInfoService,
        suwinetBijstandsregelingenService: SuwinetBijstandsregelingenService,
        suwinetUwvWerknemersverzekeringenService: SuwinetUwvWerknemersverzekeringenService,
    ): SuwiNetPluginFactory =
        SuwiNetPluginFactory(
            pluginService,
            suwinetBrpInfoService,
            suwinetDuoPersoonsInfoService,
            suwinetDuoStudiefinancieringInfoService,
            suwinetKadasterInfoService,
            suwinetRdwService,
            suwinetSvbPersoonsInfoService,
            suwinetUwvPersoonsIkvService,
            suwinetBijstandsregelingenService,
            suwinetUwvWerknemersverzekeringenService,
        )
}
