package org.remote.desktop.model.event.keyboard;

import lombok.Value;
import org.asmus.model.ELogicalEventType;
import org.asmus.model.InputControl;
import org.remote.desktop.ui.model.EKeyboardInputButton;

import java.util.Set;

@Value
public class PredictionControlEvent extends KeyboardBaseEvent {

    ELogicalEventType logical;
    String type;
    Set<InputControl> modifiers;
    boolean longPress;

    public PredictionControlEvent(Object source, EKeyboardInputButton button, ELogicalEventType logical, String type, Set<InputControl> modifiers, boolean longPress) {
        super(source, button);
        this.logical = logical;
        this.type = type;
        this.modifiers = modifiers;
        this.longPress = longPress;
    }
}
