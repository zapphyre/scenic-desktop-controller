package org.remote.desktop.model;

import lombok.Builder;
import lombok.Value;
import org.asmus.model.EMultiplicity;
import org.asmus.model.InputControl;

import java.util.HashSet;
import java.util.Set;

@Value
@Builder
public class ActionMatch {
    String trigger;
    @Builder.Default
    Set<InputControl> modifiers = new HashSet<>();

    @Builder.Default
    EMultiplicity multiplicity = EMultiplicity.CLICK;
    boolean longPress;
}
