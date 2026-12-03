package org.remote.desktop.source.impl;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.asmus.service.InputWorker;
import org.remote.desktop.component.GpadHostRepository;
import org.remote.desktop.db.dao.SettingsDao;
import org.remote.desktop.processor.ArrowsAdapter;
import org.remote.desktop.processor.ButtonAdapter;
import org.remote.desktop.processor.DigitizedTriggerAdapter;
import org.remote.desktop.processor.RepeatingAxisAdapter;
import org.remote.desktop.processor.RotaryAdapter;
import org.remote.desktop.provider.SceneProvider;
import org.remote.desktop.service.impl.SceneManager;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.zapphyre.discovery.model.WebSourceDef;

import java.util.Objects;

@Component
@RequiredArgsConstructor
public class EventSourceFactory {

    private final ButtonAdapter buttonAdapter;
    private final ArrowsAdapter arrowsAdapter;
    private final RotaryAdapter rotaryAdapter;
    private final DigitizedTriggerAdapter digitizedTriggerAdapter;
    private final RepeatingAxisAdapter axisAdapter;
    private final InputWorker worker;

    private final SettingsDao settingsDao;
    private final SceneManager xdoSceneService;
    private final SceneProvider sceneProvider;

    @Getter
    private LocalSource localSource;

    public LocalSource produceLocalSource(WebSourceDef def) {
        if (Objects.nonNull(localSource))
            return localSource;

        return localSource = LocalSource.builder()
                .worker(worker)
                .buttonAdapter(buttonAdapter)
                .arrowsAdapter(arrowsAdapter)
                .rotaryAdapter(rotaryAdapter)
                .digitizedTriggerAdapter(digitizedTriggerAdapter)
                .axisAdapter(axisAdapter)
                .definition(def)
                .sceneProvider(sceneProvider)
                .xdoSceneService(xdoSceneService)
                .settingsDao(settingsDao)
                .build();
    }

    public static WebSourceDef getLocalDef() {
        return WebSourceDef.builder()
                .baseUrl("127.0.0.1")
                .name("Local Source")
                .port(8081)
                .build();
    }

    public WebSource produceSource(WebSourceDef def, GpadHostRepository sourcesService) {
        return WebSource.builder()
                .spec(getWebclient(def.getBaseUrl(), def.getPort()))
                .buttonAdapter(buttonAdapter)
                .arrowsAdapter(arrowsAdapter)
                .rotaryAdapter(rotaryAdapter)
                .digitizedTriggerAdapter(digitizedTriggerAdapter)
                .axisAdapter(axisAdapter)
                .settingsDao(settingsDao)
                .definition(def)
                .localSource(localSource)
                .hostRepository(sourcesService)
                .build();
    }

    WebClient.RequestHeadersUriSpec<?> getWebclient(String baseUrl, int port) {
        return WebClient.builder()
                .baseUrl(String.format(createUrl(baseUrl, port) + "/api/"))
                .build()
                .get();
    }

    public static String createUrl(String baseUrl, int port) {
        return String.format("http://%s:%d", baseUrl, 8081);
    }
}
