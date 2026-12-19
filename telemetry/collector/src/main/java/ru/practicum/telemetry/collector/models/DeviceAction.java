package ru.practicum.telemetry.collector.models;

import lombok.Getter;
import lombok.Setter;
import ru.yandex.practicum.kafka.telemetry.event.ActionTypeAvro;
import ru.yandex.practicum.kafka.telemetry.event.DeviceActionAvro;

@Getter
@Setter
public class DeviceAction {
    private String sensorId;
    private ActionType type;
    private Integer value;

    public DeviceActionAvro mapToAvro() {
        return DeviceActionAvro.newBuilder()
                .setSensorId(getSensorId())
                .setType(ActionTypeAvro.valueOf(getType().name()))
                .setValue(getValue())
                .build();
    }
}










