package com.itsqmet.libreria.controller;

import com.itsqmet.libreria.model.Autor;
import com.itsqmet.libreria.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/autores")
@CrossOrigin(origins = "*")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @GetMapping
    public List<Autor> listar() { return autorService.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<Autor> buscar(@PathVariable Long id) {
        return autorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Autor autor, BindingResult result) {
        if (result.hasErrors()) return ResponseEntity.badRequest().body(result.getAllErrors());
        return ResponseEntity.status(HttpStatus.CREATED).body(autorService.guardar(autor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Autor autorDetalles, BindingResult result) {
        if (result.hasErrors()) return ResponseEntity.badRequest().body(result.getAllErrors());
        Optional<Autor> autorOpt = autorService.buscarPorId(id);
        if (autorOpt.isPresent()) {
            Autor autor = autorOpt.get();
            autor.setNombre(autorDetalles.getNombre());
            if (autorDetalles.getPerfil() != null) {
                autor.setPerfil(autorDetalles.getPerfil());
            }
            return ResponseEntity.ok(autorService.guardar(autor));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (autorService.buscarPorId(id).isPresent()) {
            autorService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}