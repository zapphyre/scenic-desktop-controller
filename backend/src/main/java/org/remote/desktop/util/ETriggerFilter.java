package org.remote.desktop.util;

import lombok.experimental.UtilityClass;
import org.asmus.model.GamepadEvent;
import org.asmus.model.InputControl;

import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;

@UtilityClass
public class ETriggerFilter {

    public static Predicate<GamepadEvent> triggerButtons() {
        return q -> q.getType().isButton();
    }

    public static Predicate<GamepadEvent> triggerDpad() {
        return q -> q.getType().isDpad();
    }

    public static Predicate<GamepadEvent> triggerRotary() {
        return q -> q.getType().isRotary();
    }

    public static Predicate<GamepadEvent> trigger(InputControl just) {
        return q -> Objects.equals(q.getType(), just);
    }

    public static Predicate<GamepadEvent> triggerIn(InputControl... controls) {
        Set<InputControl> allowed = Set.of(controls);
        return q -> allowed.contains(q.getType());
    }
}
