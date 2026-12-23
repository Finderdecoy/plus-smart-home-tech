package ru.practicum.telemetry.collector.models;

import lombok.Getter;
import lombok.Setter;
import ru.yandex.practicum.kafka.telemetry.event.ConditionOperationAvro;
import ru.yandex.practicum.kafka.telemetry.event.ConditionTypeAvro;
import ru.yandex.practicum.kafka.telemetry.event.ScenarioConditionAvro;

@Getter
@Setter
public class ScenarioCondition {
    private String sensorId;
    private ConditionType type;
    private ConditionOperation operation;
    private Object value;

    public ScenarioConditionAvro mapToAvro() {
        return ScenarioConditionAvro.newBuilder()
                .setValue(getValue())
                .setType(ConditionTypeAvro.valueOf(getType().name()))
                .setSensorId(getSensorId())
                .setOperation(ConditionOperationAvro.valueOf(getOperation().name()))
                .build();
    }
}