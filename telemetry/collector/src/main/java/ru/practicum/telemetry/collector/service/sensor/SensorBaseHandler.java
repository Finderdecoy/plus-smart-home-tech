package ru.practicum.telemetry.collector.service.sensor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;

@Slf4j
public abstract class SensorBaseHandler<T> implements SensorHandler {
    @Value("${spring.kafka.topics.sensors}")
    protected String topic;
    protected final KafkaEventProducer producer;

    public SensorBaseHandler(KafkaEventProducer producer) {
        this.producer = producer;
    }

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

        producer.send(sensorEventAvro, topic, data.getHubId(), data.getTimestamp().toEpochMilli());
    }
}
