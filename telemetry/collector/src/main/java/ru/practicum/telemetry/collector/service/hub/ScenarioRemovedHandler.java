package ru.practicum.telemetry.collector.service.hub;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.HubEvent;
import ru.practicum.telemetry.collector.models.ScenarioRemovedEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.ScenarioRemovedEventAvro;

@Component("SCENARIO_REMOVED")
public class ScenarioRemovedHandler extends HubBaseHandler<ScenarioRemovedEventAvro> {
    public ScenarioRemovedHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public ScenarioRemovedEventAvro mapToAvro(HubEvent data) {
        ScenarioRemovedEvent event = (ScenarioRemovedEvent) data;
        return ScenarioRemovedEventAvro.newBuilder()
                .setName(event.getName())
                .build();
    }
}
