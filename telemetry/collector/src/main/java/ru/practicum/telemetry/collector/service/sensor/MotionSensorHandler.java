package ru.practicum.telemetry.collector.service.sensor;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.MotionSensor;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.MotionSensorAvro;

@Component("MOTION_SENSOR_EVENT")
public class MotionSensorHandler extends SensorBaseHandler<MotionSensorAvro> {
    public MotionSensorHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public MotionSensorAvro mapToAvro(SensorEvent data) {
        MotionSensor sensor = (MotionSensor) data;
        return MotionSensorAvro.newBuilder()
                .setMotion(sensor.isMotion())
                .setLinkQuality(sensor.getLinkQuality())
                .setVoltage(sensor.getVoltage())
                .build();
    }
}
