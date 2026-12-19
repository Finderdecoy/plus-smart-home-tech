package ru.practicum.telemetry.collector.service.sensor;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.models.TemperatureSensor;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.TemperatureSensorAvro;

@Component("TEMPERATURE_SENSOR_EVENT")
public class TemperatureSensorHandler extends SensorBaseHandler<TemperatureSensorAvro> {
    public TemperatureSensorHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public TemperatureSensorAvro mapToAvro(SensorEvent data) {
        TemperatureSensor sensor = (TemperatureSensor) data;
        return TemperatureSensorAvro.newBuilder()
                .setTemperatureC(sensor.getTemperatureC())
                .setTemperatureF(sensor.getTemperatureF())
                .build();
    }
}
