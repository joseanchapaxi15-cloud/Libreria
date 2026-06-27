package com.itsqmet.libreria.controller;

import com.itsqmet.libreria.model.Perfil;
import com.itsqmet.libreria.service.PerfilService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/perfiles")
@CrossOrigin(origins = "*")
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @GetMapping
    public List<Perfil> listar() { return perfilService.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<Perfil> buscar(@PathVariable Long id) {
        return perfilService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Perfil perfil, BindingResult result) {
        if (result.hasErrors()) return ResponseEntity.badRequest().body(result.getAllErrors());
        return ResponseEntity.status(HttpStatus.CREATED).body(perfilService.guardar(perfil));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Perfil perfilDetalles, BindingResult result) {
        if (result.hasErrors()) return ResponseEntity.badRequest().body(result.getAllErrors());
        Optional<Perfil> perfilOpt = perfilService.buscarPorId(id);
        if (perfilOpt.isPresent()) {
            Perfil perfil = perfilOpt.get();
            perfil.setBiografia(perfilDetalles.getBiografia());
            perfil.setNacionalidad(perfilDetalles.getNacionalidad());
            return ResponseEntity.ok(perfilService.guardar(perfil));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (perfilService.buscarPorId(id).isPresent()) {
            perfilService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}