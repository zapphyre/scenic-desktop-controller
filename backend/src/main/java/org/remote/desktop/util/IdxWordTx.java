package org.remote.desktop.util;

import org.asmus.model.InputControl;

import java.util.Set;

@FunctionalInterface
public interface IdxWordTx {

    WordGenFun transforIdxWord(int idx, Set<InputControl> modifiers);
}
