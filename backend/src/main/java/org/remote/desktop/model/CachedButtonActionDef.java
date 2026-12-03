package org.remote.desktop.model;

import lombok.Builder;
import lombok.Value;
import org.asmus.model.EQualificationType;
import org.asmus.model.GamepadDevice;
import org.asmus.model.InputControl;

import java.util.Set;

@Value
@Builder
public class CachedButtonActionDef {

    String trigger;
    @Builder.Default
    Set<InputControl> modifiers = Set.of();
    EQualificationType qualified;
    GamepadDevice device;
}
