package ru.practicum.telemetry.collector.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class SwitchSensor extends SensorEvent {
    private boolean state;

    @Override
    public SensorTypeEvent getType() {
        return SensorTypeEvent.SWITCH_SENSOR_EVENT;
    }
}