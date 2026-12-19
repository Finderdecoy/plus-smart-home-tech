package ru.practicum.telemetry.collector.service.hub;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.DeviceAddedEvent;
import ru.practicum.telemetry.collector.models.HubEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.DeviceAddedEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.DeviceTypeAvro;

@Component("DEVICE_ADDED")
public class DeviceAddedHandler extends HubBaseHandler<DeviceAddedEventAvro> {
    public DeviceAddedHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public DeviceAddedEventAvro mapToAvro(HubEvent data) {
        DeviceAddedEvent event = (DeviceAddedEvent) data;
        return DeviceAddedEventAvro.newBuilder()
                .setId(event.getId())
                .setType(DeviceTypeAvro.valueOf(event.getDeviceType().name()))
                .build();
    }
}
