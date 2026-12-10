package com.example.NutreAppBack2.controllers.recetario;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.bind.annotation.RestController;

import com.example.NutreAppBack2.models.recetario.IngredienteReceta;
import com.example.NutreAppBack2.services.recetario.IngredienteRecetaServicio;

@RestController
@RequestMapping("/api/ingredientes-receta")
public class IngredienteRecetaControlador {

    @Autowired
    private IngredienteRecetaServicio ingredienteRecetaServicio;

    @PostMapping
    public ResponseEntity<IngredienteReceta> guardar(
            @RequestParam UUID idReceta,
            @RequestBody IngredienteReceta datos) {
        IngredienteReceta ingrediente = ingredienteRecetaServicio.guardar(idReceta, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(ingrediente);
    }

    @GetMapping
    public ResponseEntity<List<IngredienteReceta>> buscarTodos() {
        return ResponseEntity.ok(ingredienteRecetaServicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngredienteReceta> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(ingredienteRecetaServicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IngredienteReceta> modificar(
            @PathVariable UUID id,
            @RequestBody IngredienteReceta datos) {
        return ResponseEntity.ok(ingredienteRecetaServicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        ingredienteRecetaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/receta")
    public ResponseEntity<List<IngredienteReceta>> buscarPorRecetaId(
            @RequestParam UUID idReceta) {
        return ResponseEntity.ok(ingredienteRecetaServicio.buscarPorRecetaId(idReceta));
    }

    @GetMapping("/buscar/nombre-ingrediente")
    public ResponseEntity<List<IngredienteReceta>> buscarPorNombreIngrediente(
            @RequestParam String nombre) {
        return ResponseEntity.ok(
                ingredienteRecetaServicio.buscarPorNombreIngredienteContainingIgnoreCase(nombre));
    }

    @GetMapping("/buscar/producto")
    public ResponseEntity<List<IngredienteReceta>> buscarPorIdProducto(
            @RequestParam UUID idProducto) {
        return ResponseEntity.ok(ingredienteRecetaServicio.buscarPorIdProducto(idProducto));
    }
}
