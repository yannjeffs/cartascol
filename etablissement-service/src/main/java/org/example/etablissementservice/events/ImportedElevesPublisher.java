package org.example.etablissementservice.events;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class ImportedElevesPublisher {
    public static final String TOPIC = "eleves.importes";
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    /** Ne lève jamais d'exception : un échec Kafka ne doit pas faire échouer l'import. */
    public void publish(ImportedElevesEvent event) {
        try {
            String json = jsonMapper.writeValueAsString(event);
            kafkaTemplate.send(TOPIC, event.idEcole().toString(), json)
                    .whenComplete((result, error) -> {
                        if (error != null)
                            log.error("Echec de publication de l'évènement {} ({})",
                                    TOPIC, event.idImport(), error);
                        else
                            log.info("Evènement {} publié : import {}, {} élève(s)",
                                    TOPIC, event.idImport(), event.idEleves().size());
                    });
        } catch (RuntimeException e) {
            log.error("Impossible de publier l'événement {} ({})", TOPIC, event.idImport(), e);
        }
    }
}
