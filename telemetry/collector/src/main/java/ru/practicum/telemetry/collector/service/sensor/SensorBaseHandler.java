package ru.practicum.telemetry.collector.service.sensor;

import lombok.extern.slf4j.Slf4j;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.practicum.telemetry.collector.utils.KafkaTopic;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;

@Slf4j
public abstract class SensorBaseHandler<T> implements SensorHandler {
    public SensorBaseHandler(KafkaEventProducer producer) {
        this.producer = producer;
    }

    protected final KafkaEventProducer producer;

    public abstract T mapToAvro(SensorEvent data);

    @Override
    public void sendToKafka(SensorEvent data) {
        T payload = mapToAvro(data);

        SensorEventAvro sensorEventAvro = SensorEventAvro.newBuilder()
                .setId(data.getId())
                .setHubId(data.getHubId())
                .setTimestamp(data.getTimestamp())
                .setPayload(payload)
                .build();
        log.debug("Отправка event = {}, в topic = {}", sensorEventAvro, KafkaTopic.SENSOR_TOPIC);
        producer.send(sensorEventAvro, KafkaTopic.SENSOR_TOPIC);
    }
}
