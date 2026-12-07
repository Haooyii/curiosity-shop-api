package com.joyfe.curiosityshop.controller;

import com.joyfe.curiosityshop.dto.BuildRequest;
import com.joyfe.curiosityshop.dto.BuildResponse;
import com.joyfe.curiosityshop.dto.BuildStatusChange;
import com.joyfe.curiosityshop.model.BuildType;
import com.joyfe.curiosityshop.service.BuildService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/builds")
public class BuildController {

    private final BuildService buildService;

    public BuildController(BuildService buildService) {
        this.buildService = buildService;
    }

    // GET /api/v1/builds?type=TANK&heroId=1; los dos filtros son opcionales y se pueden combinar
    @GetMapping
    public List<BuildResponse> findAll(@RequestParam(required = false) BuildType type,
                                       @RequestParam(required = false) Long heroId) {
        return buildService.findAll(type, heroId);
    }

    @GetMapping("/{id}")
    public BuildResponse findById(@PathVariable Long id) {
        return buildService.findById(id);
    }

    // El heroId va en el cuerpo, como el teamId del enunciado
    @PostMapping
    public ResponseEntity<BuildResponse> create(@RequestBody BuildRequest request) {
        BuildResponse created = buildService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public BuildResponse replace(@PathVariable Long id, @RequestBody BuildRequest request) {
        return buildService.replace(id, request);
    }

    // PATCH /api/v1/builds/1  {"status": "PUBLISHED"}: solo cambia el estado
    @PatchMapping("/{id}")
    public BuildResponse changeStatus(@PathVariable Long id, @RequestBody BuildStatusChange change) {
        return buildService.changeStatus(id, change);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        buildService.delete(id);
    }
}
