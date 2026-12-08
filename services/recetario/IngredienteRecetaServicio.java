package com.example.NutreAppBack2.services.recetario;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.models.recetario.IngredienteReceta;
import com.example.NutreAppBack2.repositories.recetario.IIngredienteRecetaRepositorio;
import com.example.NutreAppBack2.repositories.recetario.IRecetaRepositorio;
import com.example.NutreAppBack2.validations.recetario.IngredienteRecetaValidacion;

@Service
public class IngredienteRecetaServicio {

    @Autowired
    private IIngredienteRecetaRepositorio ingredienteRecetaRepositorio;

    @Autowired
    private IRecetaRepositorio recetaRepositorio;

    @Autowired
    private IngredienteRecetaValidacion ingredienteRecetaValidacion;

    public IngredienteReceta guardar(UUID idReceta, IngredienteReceta datos) {
        validarDatosPresentes(datos);
        ingredienteRecetaValidacion.validarNombreIngrediente(datos.getNombreIngrediente());
        ingredienteRecetaValidacion.validarCantidad(datos.getCantidad());
        ingredienteRecetaValidacion.validarRecetaExiste(idReceta);

        datos.setReceta(recetaRepositorio.findById(idReceta)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "La receta indicada no existe.")));
        return ingredienteRecetaRepositorio.save(datos);
    }

    public IngredienteReceta buscarPorId(UUID id) {
        return ingredienteRecetaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "El ingrediente de receta indicado no existe."));
    }

    public List<IngredienteReceta> buscarTodos() {
        return ingredienteRecetaRepositorio.findAll();
    }

    public IngredienteReceta modificar(UUID id, IngredienteReceta datos) {
        IngredienteReceta ingredienteExistente = buscarPorId(id);
        validarDatosPresentes(datos);
        ingredienteRecetaValidacion.validarNombreIngrediente(datos.getNombreIngrediente());
        ingredienteRecetaValidacion.validarCantidad(datos.getCantidad());

        ingredienteExistente.setNombreIngrediente(datos.getNombreIngrediente());
        ingredienteExistente.setCantidad(datos.getCantidad());
        ingredienteExistente.setUnidadMedida(datos.getUnidadMedida());
        ingredienteExistente.setIdProducto(datos.getIdProducto());

        return ingredienteRecetaRepositorio.save(ingredienteExistente);
    }

    public boolean eliminar(UUID id) {
        buscarPorId(id);
        ingredienteRecetaRepositorio.deleteById(id);
        return true;
    }

    public List<IngredienteReceta> buscarPorRecetaId(UUID idReceta) {
        return ingredienteRecetaRepositorio.findByRecetaId(idReceta);
    }

    public List<IngredienteReceta> buscarPorNombreIngredienteContainingIgnoreCase(String nombre) {
        return ingredienteRecetaRepositorio.findByNombreIngredienteContainingIgnoreCase(nombre);
    }

    public List<IngredienteReceta> buscarPorIdProducto(UUID idProducto) {
        return ingredienteRecetaRepositorio.findByIdProducto(idProducto);
    }

    private void validarDatosPresentes(IngredienteReceta datos) {
        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Los datos del ingrediente de receta son obligatorios.");
        }
    }
}
