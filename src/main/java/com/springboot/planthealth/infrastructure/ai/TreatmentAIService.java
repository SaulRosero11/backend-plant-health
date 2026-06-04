package com.springboot.planthealth.infrastructure.ai;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * Genera recomendaciones de tratamiento usando OpenAI gpt-4o-mini.
 * Estrategia de ahorro de tokens:
 *   - System prompt corto y reutilizable (cacheado por OpenAI)
 *   - User message mínimo: solo los datos esenciales
 *   - max_tokens: 200 (suficiente para 3 oraciones)
 *   - temperature: 0.2 (respuestas consistentes, sin divagaciones)
 */
@Service
@Slf4j
public class TreatmentAIService {

    @Value("${openai.api.key:}")
    private String apiKey;

    @Value("${openai.model:gpt-4o-mini}")
    private String model;

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://api.openai.com")
            .build();

    private static final String SYSTEM_PROMPT =
            "Eres un agrónomo experto. Responde SOLO en español, en máximo 3 oraciones. " +
            "Sé específico: indica el producto exacto (nombre comercial si aplica), " +
            "dosis aproximada y frecuencia. Sin introducción ni conclusión.";

    public String generateTreatment(String cropDisplayName, String diseaseName, double confidence) {
        return generateTreatment(cropDisplayName, diseaseName, confidence, null);
    }

    public String generateTreatment(String cropDisplayName, String diseaseName,
                                     double confidence, Double treatmentProgress) {
        if (apiKey == null || apiKey.isBlank() || diseaseName == null || diseaseName.isBlank()) {
            return null;
        }
        try {
            String progressCtx = (treatmentProgress != null && treatmentProgress > 0)
                    ? String.format(" Tratamiento previo aplicado: %.0f%%.", treatmentProgress)
                    : "";
            String userMsg = String.format(
                "Cultivo: %s. Enfermedad: %s (%.0f%% confianza).%s ¿Siguiente tratamiento recomendado?",
                cropDisplayName, diseaseName, confidence, progressCtx
            );

            var body = Map.of(
                "model",       model,
                "max_tokens",  200,
                "temperature", 0.2,
                "messages", List.of(
                    Map.of("role", "system", "content", SYSTEM_PROMPT),
                    Map.of("role", "user",   "content", userMsg)
                )
            );

            @SuppressWarnings("unchecked")
            Map<String, Object> resp = restClient.post()
                    .uri("/v1/chat/completions")
                    .header("Authorization", "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(Map.class);

            if (resp == null) return null;

            @SuppressWarnings("unchecked")
            var choices = (List<Map<String, Object>>) resp.get("choices");
            if (choices == null || choices.isEmpty()) return null;

            @SuppressWarnings("unchecked")
            var message = (Map<String, Object>) choices.get(0).get("message");
            return message != null ? (String) message.get("content") : null;

        } catch (Exception ex) {
            log.warn("OpenAI treatment generation failed: {}", ex.getMessage());
            return null;
        }
    }
}
