package ru.practicum.telemetry.collector.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class MotionSensor extends SensorEvent {
    private int linkQuality;
    private boolean motion;
    private int voltage;

    @Override
    public SensorTypeEvent getType() {
        return SensorTypeEvent.MOTION_SENSOR_EVENT;
    }
}