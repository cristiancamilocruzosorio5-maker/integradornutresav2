package com.example.NutreAppBack2.repositories.recetario;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.NutreAppBack2.models.recetario.Receta;

@Repository
public interface IRecetaRepositorio extends JpaRepository<Receta, UUID> {
}
