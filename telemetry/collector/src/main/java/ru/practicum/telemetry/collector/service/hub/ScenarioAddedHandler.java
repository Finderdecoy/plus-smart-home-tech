package ru.practicum.telemetry.collector.service.hub;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.DeviceAction;
import ru.practicum.telemetry.collector.models.HubEvent;
import ru.practicum.telemetry.collector.models.ScenarioAddedEvent;
import ru.practicum.telemetry.collector.models.ScenarioCondition;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.ScenarioAddedEventAvro;

@Component("SCENARIO_ADDED")
public class ScenarioAddedHandler extends HubBaseHandler<ScenarioAddedEventAvro> {
    public ScenarioAddedHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    protected ScenarioAddedEventAvro mapToAvro(HubEvent data) {
        ScenarioAddedEvent event = (ScenarioAddedEvent) data;
        return ScenarioAddedEventAvro.newBuilder()
                .setName(event.getName())
                .setConditions(event.getConditions().stream()
                        .map(ScenarioCondition::mapToAvro).toList())
                .setActions(event.getActions().stream()
                        .map(DeviceAction::mapToAvro).toList())
                .build();
    }
}
