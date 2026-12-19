package ru.practicum.telemetry.collector.service.hub;

import org.apache.avro.specific.SpecificRecordBase;
import ru.practicum.telemetry.collector.models.HubEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.practicum.telemetry.collector.utils.KafkaTopic;
import ru.yandex.practicum.kafka.telemetry.event.HubEventAvro;

public abstract class HubBaseHandler<T extends SpecificRecordBase> implements HubHandler {
    protected final KafkaEventProducer producer;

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

        producer.send(hubEventAvro, KafkaTopic.HUB_TOPIC);
    }
}
