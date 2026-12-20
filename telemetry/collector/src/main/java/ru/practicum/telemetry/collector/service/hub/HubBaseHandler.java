package ru.practicum.telemetry.collector.service.hub;

import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.beans.factory.annotation.Value;
import ru.practicum.telemetry.collector.models.HubEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.HubEventAvro;

public abstract class HubBaseHandler<T extends SpecificRecordBase> implements HubHandler {
    protected final KafkaEventProducer producer;
    @Value("${spring.kafka.topics.hubs}")
    protected String topic;

    public HubBaseHandler(KafkaEventProducer producer) {
        this.producer = producer;
    }

    protected abstract T mapToAvro(HubEvent data);

    @Override
    public void sendToKafka(HubEvent data) {
        T payload = mapToAvro(data);

        HubEventAvro hubEventAvro = ru.yandex.practicum.kafka.telemetry.event.HubEventAvro.newBuilder()
                .setHubId(data.getHubId())
                .setTimestamp(data.getTimestamp())
                .setPayload(payload)
                .build();

        producer.send(hubEventAvro, topic, data.getHubId(), data.getTimestamp().toEpochMilli());
    }
}
