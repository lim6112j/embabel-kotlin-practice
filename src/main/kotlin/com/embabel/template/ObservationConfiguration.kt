package com.embabel.template

import io.micrometer.observation.ObservationRegistry
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ObservationConfiguration {
    @Bean
    @ConditionalOnMissingBean(ObservationRegistry::class)
    fun observationRegistry(): ObservationRegistry = ObservationRegistry.create()
}
