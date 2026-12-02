package org.remote.desktop.service.impl;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.asmus.model.DeviceDescription;
import org.asmus.model.InputControl;
import org.asmus.service.ControllerComposer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TriggerService {

    @Getter
    private final List<String> allLogicalTriggerNames;
    private final ControllerComposer composer;

    public List<String> getAllModifierNames() {
        return composer.describeAllControls().keySet().stream()
                .filter(InputControl::isButton)
                .map(InputControl::getCode)
                .toList();
    }

    public List<DeviceDescription> describeDevices() {
        return composer.describeSelf();
    }
}
