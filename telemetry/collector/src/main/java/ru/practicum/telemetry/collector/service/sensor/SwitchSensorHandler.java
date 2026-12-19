package ru.practicum.telemetry.collector.service.sensor;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.models.SwitchSensor;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.SwitchSensorAvro;

@Component("SWITCH_SENSOR_EVENT")
public class SwitchSensorHandler extends SensorBaseHandler<SwitchSensorAvro> {
    public SwitchSensorHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public SwitchSensorAvro mapToAvro(SensorEvent data) {
        SwitchSensor sensor = (SwitchSensor) data;
        return SwitchSensorAvro.newBuilder()
                .setState(sensor.isState())
                .build();
    }
}
