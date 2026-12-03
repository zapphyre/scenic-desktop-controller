package org.remote.desktop.controller.impl;

import lombok.RequiredArgsConstructor;
import org.asmus.model.AxisReading;
import org.asmus.model.PolarCoords;
import org.asmus.model.RotaryStep;
import org.asmus.model.TimedValue;
import org.asmus.service.InputWorker;
import org.remote.desktop.component.GpadHostRepository;
import org.remote.desktop.source.ConnectableSource;
import org.remote.desktop.source.impl.LocalSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

import static org.asmus.builder.AxisEventFactory.leftStickStream;
import static org.asmus.builder.AxisEventFactory.rightStickStream;

@RestController
@RequestMapping("${api.prefix}/raw-event")
@RequiredArgsConstructor
public class RawSourceCtrl {

    public static final String RAW_EVT_BASE = "polarCoords";
    private final InputWorker worker;
    private final GpadHostRepository repository;

    @GetMapping("button")
    public Flux<List<TimedValue>> getGpadButtonStateStream() {
        ConnectableSource localSource = repository.getLocalSource();

        return worker.getButtonStream()
                .doOnSubscribe(q -> localSource.disconnect())
                .doOnTerminate(localSource::connect);
    }

    @GetMapping("axis")
    public Flux<AxisReading> getGpadAxisStateStream() {
        return worker.getAxisStream().publish().autoConnect();
    }

    @GetMapping("rotary")
    public Flux<RotaryStep> getGpadRotaryStateStream() {
        return worker.getRotaryStream().publish().autoConnect();
    }

    @GetMapping("left-stick")
    public Flux<PolarCoords> getLeftAxisPolarCoordsStream() {
        return leftStickStream().polarProducer(worker);
    }

    @GetMapping("right-stick")
    public Flux<PolarCoords> getRightAxisPolarCoordsStream() {
        return rightStickStream().polarProducer(worker);
    }
}
