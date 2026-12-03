package org.remote.desktop.source.impl;

import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import lombok.extern.slf4j.Slf4j;
import org.asmus.service.InputWorker;
import org.remote.desktop.db.dao.SettingsDao;
import org.remote.desktop.model.ESourceEvent;
import org.remote.desktop.provider.SceneProvider;
import org.remote.desktop.service.impl.SceneManager;

@Slf4j
@SuperBuilder
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class LocalSource extends BaseSource {

    InputWorker worker;

    SettingsDao settingsDao;
    SceneManager xdoSceneService;
    SceneProvider sceneProvider;

    @Override
    public ESourceEvent connect() {
        log.info("connecting local source");

        connectAndRemember(worker.getButtonStream(), buttonAdapter.getButtonConsumer());
        connectAndRemember(worker.getRotaryStream(), rotaryAdapter.getRotaryConsumer());
        connectAndRemember(worker.getAxisStream(), arrowsAdapter.getArrowConsumer());

        connectAndRemember(worker.getAxisStream(), digitizedTriggerAdapter.getLeftTriggerProcessor());
        connectAndRemember(worker.getAxisStream(), digitizedTriggerAdapter.getRightTriggerProcessor());

        connectAndRemember(worker.getAxisStream(), digitizedTriggerAdapter.getLeftStepTriggerProcessor());
        connectAndRemember(worker.getAxisStream(), digitizedTriggerAdapter.getRightStepTriggerProcessor());

        connectAndRemember(worker.getAxisStream(), axisAdapter.leftAxis());
        connectAndRemember(worker.getAxisStream(), axisAdapter.rightAxis());

        return state = ESourceEvent.CONNECTED;
    }

    @Override
    public boolean isConnected() {
        return state == ESourceEvent.CONNECTED;
    }
}
