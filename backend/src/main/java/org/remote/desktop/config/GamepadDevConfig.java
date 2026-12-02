package org.remote.desktop.config;

import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.asmus.builder.AxisEventProcessorFactory;
import org.asmus.builder.IntrospectedEventFactory;
import org.asmus.service.ControllerComposer;
import org.asmus.service.JoyWorker;
import org.asmus.service.LoupedeckWorker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class GamepadDevConfig {

    private final ControllerComposer composer = ControllerComposer.of(
            new JoyWorker(0, 1),
            new LoupedeckWorker()
    );
    private final Runnable composerDisposable = composer.start();

    @Bean
    public ControllerComposer controllerComposer() {
        return composer;
    }

    @Bean
    public IntrospectedEventFactory introspectedEventFactory() {
        return new IntrospectedEventFactory();
    }

    @Bean
    public AxisEventProcessorFactory axisEventProcessorFactory() {
        return new AxisEventProcessorFactory();
    }

    @PreDestroy
    void cleanup() {
        composerDisposable.run();
    }
}
