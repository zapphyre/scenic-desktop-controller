package org.remote.desktop.controller.impl;

import lombok.RequiredArgsConstructor;
import org.asmus.model.DeviceDescription;
import org.remote.desktop.model.vto.SceneVto;
import org.remote.desktop.service.impl.SceneService;
import org.remote.desktop.service.impl.TriggerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/scene")
@RequiredArgsConstructor
public class SceneCtrl {

    private final TriggerService triggerService;
    private final SceneService sceneService;

    @GetMapping("all/{mode}")
    public List<SceneVto> getAllScenes(@PathVariable("mode") String mode) {
        return sceneService.getAllSceneVtos(mode);
    }

    @GetMapping("{name}")
    public SceneVto getScene(@PathVariable("name") String name) {
        return sceneService.getSceneByName(name);
    }

    @PostMapping
    public Long saveScene(@RequestBody SceneVto sceneVto) {
        return sceneService.create(sceneVto);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateScene(@RequestBody SceneVto sceneVto) {
        sceneService.update(sceneVto);
    }

    @GetMapping("triggers")
    public List<String> getAllTriggers() {
        return triggerService.getAllLogicalTriggerNames();
    }

    @GetMapping("modifiers")
    public List<String> getAllModifiers() {
        return triggerService.getAllModifierNames();
    }

    @GetMapping("devices/describe")
    public List<DeviceDescription> describeDevices() {
        return triggerService.describeDevices();
    }

    @DeleteMapping("{sceneId}")
    public void removeScene(@PathVariable("sceneId") Long sceneId) {
        sceneService.delete(sceneId);
    }
}
