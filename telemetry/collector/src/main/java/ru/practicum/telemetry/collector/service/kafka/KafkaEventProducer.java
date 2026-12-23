package ru.practicum.telemetry.collector.service.kafka;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.avro.specific.SpecificRecordBase;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Component
@Slf4j
public class KafkaEventProducer implements AutoCloseable {
    private final Producer<String, SpecificRecordBase> producer;

    public KafkaEventProducer(@Value("${spring.kafka.producer.bootstrap-servers}") String server,
                              @Value("${spring.kafka.producer.value-serializer}") String valueSerializer,
                              @Value("${spring.kafka.producer.key-serializer}") String keySerializer) {
        Properties config = new Properties();
        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, server);
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, keySerializer);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, valueSerializer);
        this.producer = new KafkaProducer<>(config);
    }

    public void send(SpecificRecordBase data, String topic, String key, Long timestamp) {
        ProducerRecord<String, SpecificRecordBase> record = new ProducerRecord<>(topic, null, timestamp, key, data);
        producer.send(record, (metadata, exception) -> {
            if (exception != null) {
                log.error("Ошибка отправки данных : {}, в топик {}", data, topic, exception);
            } else {
                log.debug("Успешная отправка данных : {} , в топик {}", metadata.toString(), metadata.topic());
            }
        });
    }

    @PreDestroy
    @Override
    public void close() {
        producer.close();
    }
}
