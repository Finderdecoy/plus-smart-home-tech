package ru.practicum.telemetry.collector.service.sensor;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.ClimateSensor;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.ClimateSensorAvro;

@Component("CLIMATE_SENSOR_EVENT")
public class ClimateSensorHandler extends SensorBaseHandler<ClimateSensorAvro> {
    public ClimateSensorHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public ClimateSensorAvro mapToAvro(SensorEvent data) {
        ClimateSensor sensor = (ClimateSensor) data;
        return ClimateSensorAvro.newBuilder()
                .setCo2Level(sensor.getCo2Level())
                .setHumidity(sensor.getHumidity())
                .setTemperatureC(sensor.getTemperatureC())
                .build();
    }
}
