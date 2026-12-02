package org.remote.desktop.ui.model;

import org.asmus.model.InputControl;

import java.util.Set;

@FunctionalInterface
public interface ModifiedIndexedTransformer {

    IndexLetterAction modifiedBy(Set<InputControl> modifiers);
}

