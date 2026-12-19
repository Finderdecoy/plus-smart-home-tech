package ru.practicum.telemetry.collector.models;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class DeviceAddedEvent extends HubEvent {
    private String id;
    private DeviceType deviceType;

    @Override
    public HubTypeEvent getType() {
        return HubTypeEvent.DEVICE_ADDED;
    }
}