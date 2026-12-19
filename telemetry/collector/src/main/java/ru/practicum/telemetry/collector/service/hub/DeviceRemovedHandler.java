package ru.practicum.telemetry.collector.service.hub;

import org.springframework.stereotype.Component;
import ru.practicum.telemetry.collector.models.DeviceRemovedEvent;
import ru.practicum.telemetry.collector.models.HubEvent;
import ru.practicum.telemetry.collector.service.kafka.KafkaEventProducer;
import ru.yandex.practicum.kafka.telemetry.event.DeviceRemovedEventAvro;

@Component("DEVICE_REMOVED")
public class DeviceRemovedHandler extends HubBaseHandler<DeviceRemovedEventAvro> {
    public DeviceRemovedHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public DeviceRemovedEventAvro mapToAvro(HubEvent data) {
        DeviceRemovedEvent event = (DeviceRemovedEvent) data;
        return DeviceRemovedEventAvro.newBuilder()
                .setId(event.getId())
                .build();
    }
}
