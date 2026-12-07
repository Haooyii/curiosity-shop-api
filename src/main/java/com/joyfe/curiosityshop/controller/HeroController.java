package com.joyfe.curiosityshop.controller;

import com.joyfe.curiosityshop.dto.BuildResponse;
import com.joyfe.curiosityshop.dto.HeroRequest;
import com.joyfe.curiosityshop.dto.HeroResponse;
import com.joyfe.curiosityshop.dto.HeroStatsResponse;
import com.joyfe.curiosityshop.model.HeroRole;
import com.joyfe.curiosityshop.service.BuildService;
import com.joyfe.curiosityshop.service.HeroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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

// Solo HTTP: lee la petición, llama al servicio y construye la respuesta.
@RestController
@RequestMapping("/api/v1/heroes")
public class HeroController {

    private final HeroService heroService;
    private final BuildService buildService;

    public HeroController(HeroService heroService, BuildService buildService) {
        this.heroService = heroService;
        this.buildService = buildService;
    }

    @GetMapping
    public List<HeroResponse> findAll(@RequestParam(required = false) HeroRole role) {
        return heroService.findAll(role);
    }

    @GetMapping("/{id}")
    public HeroResponse findById(@PathVariable Long id) {
        return heroService.findById(id);
    }

    // Subrecurso: las builds de un héroe. Las da BuildService, que es quien sabe de builds.
    @GetMapping("/{id}/builds")
    public List<BuildResponse> builds(@PathVariable Long id) {
        return buildService.findByHero(id);
    }

    // Ampliación 11: resumen de sus builds calculado con Streams
    @GetMapping("/{id}/stats")
    public HeroStatsResponse stats(@PathVariable Long id) {
        return buildService.statsForHero(id);
    }

    @PostMapping
    public ResponseEntity<HeroResponse> create(@RequestBody HeroRequest request) {
        HeroResponse created = heroService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public HeroResponse replace(@PathVariable Long id, @RequestBody HeroRequest request) {
        return heroService.replace(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        heroService.delete(id);
    }
}
