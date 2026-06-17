package com.embabel.template

import com.embabel.agent.openai.OpenAiCompatibleModelFactory
import com.embabel.agent.spi.LlmService
import com.embabel.common.ai.model.PerTokenPricingModel
import io.micrometer.observation.ObservationRegistry
import java.time.LocalDate
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class CustomOpenAiCompatibleModels(
        @Value("\${OPENROUTER_BASE_URL:https://openrouter.ai/api}") baseUrl: String?,
        @Value("\${OPENROUTER_API_KEY}") apiKey: String,
        observationRegistry: ObservationRegistry,
) :
        OpenAiCompatibleModelFactory(
                baseUrl = baseUrl,
                apiKey = apiKey,
                completionsPath = null,
                embeddingsPath = null,
                observationRegistry = observationRegistry
        ) {

        @Bean
        fun myGreatModel(): LlmService<*> {
                // Call superclass method
                return openAiCompatibleLlm(
                        model = "anthropic/claude-3.5-haiku",
                        provider = "openrouter",
                        knowledgeCutoffDate = LocalDate.of(2025, 1, 1),
                        pricingModel =
                                PerTokenPricingModel(
                                        usdPer1mInputTokens = .40,
                                        usdPer1mOutputTokens = 1.6,
                                )
                )
        }
}
