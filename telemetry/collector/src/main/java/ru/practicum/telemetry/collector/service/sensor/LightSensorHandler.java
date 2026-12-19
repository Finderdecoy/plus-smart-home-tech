package ru.practicum.telemetry.collector.service.sensor;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.LightSensor;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.LightSensorAvro;

@Component("LIGHT_SENSOR_EVENT")
public class LightSensorHandler extends SensorBaseHandler<LightSensorAvro> {
    public LightSensorHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public LightSensorAvro mapToAvro(SensorEvent data) {
        LightSensor sensor = (LightSensor) data;
        return LightSensorAvro.newBuilder()
                .setLinkQuality(sensor.getLinkQuality())
                .setLuminosity(sensor.getLuminosity())
                .build();
    }
}
