package ru.practicum.telemetry.collector.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class LightSensor extends SensorEvent {
    private int linkQuality;
    private int luminosity;

    @Override
    public SensorTypeEvent getType() {
        return SensorTypeEvent.LIGHT_SENSOR_EVENT;
    }
}
