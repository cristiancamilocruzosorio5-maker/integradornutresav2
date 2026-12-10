package com.example.NutreAppBack2.validations.recetario;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.repositories.recetario.IRecetaRepositorio;

@Component
public class IngredienteRecetaValidacion {

    @Autowired
    private IRecetaRepositorio recetaRepositorio;

    public void validarNombreIngrediente(String nombreIngrediente) {
        if (nombreIngrediente == null || nombreIngrediente.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre del ingrediente es obligatorio.");
        }

        int longitud = nombreIngrediente.trim().length();
        if (longitud < 2 || longitud > 80) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre del ingrediente debe tener entre 2 y 80 caracteres.");
        }
    }

    public void validarCantidad(Double cantidad) {
        if (cantidad == null || !(cantidad > 0)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La cantidad es obligatoria y debe ser mayor que 0.");
        }
    }

    public void validarRecetaExiste(UUID idReceta) {
        if (idReceta == null || !recetaRepositorio.existsById(idReceta)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La receta indicada no existe.");
        }
    }
}
