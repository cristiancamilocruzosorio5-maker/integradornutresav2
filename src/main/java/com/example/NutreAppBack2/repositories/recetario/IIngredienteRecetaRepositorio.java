package com.example.NutreAppBack2.repositories.recetario;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.NutreAppBack2.models.recetario.IngredienteReceta;

@Repository
public interface IIngredienteRecetaRepositorio extends JpaRepository<IngredienteReceta, UUID> {

    List<IngredienteReceta> findByRecetaId(UUID idReceta);

    List<IngredienteReceta> findByNombreIngredienteContainingIgnoreCase(String nombre);

    List<IngredienteReceta> findByIdProducto(UUID idProducto);
}
