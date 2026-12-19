package ru.practicum.telemetry.collector.service.kafka;

import jakarta.annotation.PreDestroy;
import org.apache.avro.specific.SpecificRecordBase;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.VoidSerializer;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Component
public class KafkaEventProducer<E extends SpecificRecordBase> implements AutoCloseable {
    private final Producer<Void, E> producer;

    public KafkaEventProducer() {
        Properties config = new Properties();
        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, VoidSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, GeneralSerializerKafka.class);
        this.producer = new KafkaProducer<>(config);
    }

    public void send(E data, String topic) {
        try {
            ProducerRecord<Void, E> record = new ProducerRecord<>(topic, null, data);
            producer.send(record);
            producer.flush();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PreDestroy
    @Override
    public void close() throws Exception {
        producer.close();
    }
}
